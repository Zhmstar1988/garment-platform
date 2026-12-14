package com.garment.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.garment.common.core.exception.BusinessException;
import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.warehouse.client.InspectionClient;
import com.garment.warehouse.client.OrderClient;
import com.garment.warehouse.entity.do.GarmentOutDO;
import com.garment.warehouse.entity.do.GarmentStockDO;
import com.garment.warehouse.entity.dto.GarmentOutDTO;
import com.garment.warehouse.entity.dto.GarmentStockDTO;
import com.garment.warehouse.mapper.GarmentOutMapper;
import com.garment.warehouse.mapper.GarmentStockMapper;
import com.garment.warehouse.service.WarehouseService;
import io.seata.spring.annotation.GlobalTransactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 成衣仓库服务实现
 * - 库存 CRUD
 * - 分布式事务出库（Seata AT 模式）
 */
@Service
public class WarehouseServiceImpl implements WarehouseService {

    private static final Logger log = LoggerFactory.getLogger(WarehouseServiceImpl.class);

    @Autowired
    private GarmentStockMapper stockMapper;

    @Autowired
    private GarmentOutMapper outMapper;

    @Autowired
    private InspectionClient inspectionClient;

    @Autowired
    private OrderClient orderClient;

    @Autowired(required = false)
    private StreamBridge streamBridge;

    // ==================== 库存 CRUD ====================

    @Override
    public R<PageResult<GarmentStockDTO>> stockPage(PageQuery q) {
        Page<GarmentStockDO> page = new Page<>(q.getPageNum(), q.getPageSize());
        IPage<GarmentStockDO> result = stockMapper.selectPage(page, new LambdaQueryWrapper<>());
        List<GarmentStockDTO> records = result.getRecords().stream().map(this::toStockDTO).collect(Collectors.toList());
        return R.ok(new PageResult<>(result.getTotal(), q.getPageNum(), q.getPageSize(), records));
    }

    @Override
    public R<Long> createStock(GarmentStockDTO dto) {
        GarmentStockDO stock = new GarmentStockDO();
        stock.setChengpinbianhao(dto.getChengpinbianhao());
        stock.setChengpinmingcheng(dto.getChengpinmingcheng());
        stock.setShifouhege(dto.getShifouhege());
        stock.setJianyanren(dto.getJianyanren());
        stock.setShuliang(dto.getShuliang());
        stock.setRukushijian(LocalDateTime.now());
        stockMapper.insert(stock);
        return R.ok(stock.getId());
    }

    @Override
    public R<Void> updateStock(GarmentStockDTO dto) {
        GarmentStockDO stock = stockMapper.selectById(dto.getId());
        if (stock == null) {
            throw new BusinessException("仓库记录不存在: " + dto.getId());
        }
        if (dto.getShuliang() != null) stock.setShuliang(dto.getShuliang());
        if (dto.getChengpinmingcheng() != null) stock.setChengpinmingcheng(dto.getChengpinmingcheng());
        stockMapper.updateById(stock);
        return R.ok();
    }

    @Override
    public R<Void> deleteStock(Long id) {
        if (stockMapper.selectById(id) == null) {
            throw new BusinessException("仓库记录不存在: " + id);
        }
        stockMapper.deleteById(id);
        return R.ok();
    }

    // ==================== 出库 CRUD ====================

    @Override
    public R<PageResult<GarmentOutDTO>> outPage(PageQuery q) {
        Page<GarmentOutDO> page = new Page<>(q.getPageNum(), q.getPageSize());
        IPage<GarmentOutDO> result = outMapper.selectPage(page, new LambdaQueryWrapper<>());
        List<GarmentOutDTO> records = result.getRecords().stream().map(this::toOutDTO).collect(Collectors.toList());
        return R.ok(new PageResult<>(result.getTotal(), q.getPageNum(), q.getPageSize(), records));
    }

    @Override
    public R<Long> createOut(GarmentOutDTO dto) {
        GarmentOutDO out = new GarmentOutDO();
        out.setChengpinbianhao(dto.getChengpinbianhao());
        out.setChengpinmingcheng(dto.getChengpinmingcheng());
        out.setChukushijian(LocalDateTime.now());
        out.setChukuquxiang(dto.getChukuquxiang());
        out.setShuliang(dto.getShuliang());
        outMapper.insert(out);
        return R.ok(out.getId());
    }

    // ==================== 分布式事务：成衣出库 ====================

    /**
     * 成衣出库 - Seata AT 模式全局事务
     * <p>
     * 执行流程：
     * 1. 调用 inspection-service 检查成品检验是否合格
     * 2. 本地：扣减 chengyicangku 仓库库存
     * 3. 本地：创建 chengyichuku 出库记录
     * 4. 调用 order-service 更新订单生产进度为已发货
     * <p>
     * 任何步骤失败，整个事务回滚。
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class, timeoutMills = 30000, name = "garmentOutbound")
    public GarmentOutDO outboundGarment(GarmentOutDTO dto) {
        log.info("[分布式事务] 成衣出库开始, chengpinbianhao={}, dingdanbianhao={}",
                dto.getChengpinbianhao(), dto.getDingdanbianhao());

        // 1. 远程调用：检验服务检查是否合格
        InspectionClient.InspectionResp insp = inspectionClient.findByChengpinbianhao(dto.getChengpinbianhao()).getData();
        if (insp == null || !"合格".equals(insp.getShifouhege())) {
            throw new BusinessException("订单未完成合格检验，禁止出库！检验结果：" +
                    (insp != null ? insp.getShifouhege() : "无检验记录"));
        }
        log.info("[分布式事务] 检验通过, shifouhege=合格");

        // 2. 本地事务：检查并扣减仓库库存
        GarmentStockDO stock = stockMapper.selectOne(
                new LambdaQueryWrapper<GarmentStockDO>()
                        .eq(GarmentStockDO::getChengpinbianhao, dto.getChengpinbianhao())
        );
        if (stock == null) {
            throw new BusinessException("仓库中不存在该成品：" + dto.getChengpinbianhao());
        }

        int stockQty = Integer.parseInt(stock.getShuliang() != null ? stock.getShuliang() : "0");
        int outQty = Integer.parseInt(dto.getShuliang() != null ? dto.getShuliang() : "0");
        if (stockQty < outQty) {
            throw new BusinessException("库存不足，当前库存=" + stockQty + "，需要出库=" + outQty);
        }
        stock.setShuliang(String.valueOf(stockQty - outQty));
        stockMapper.updateById(stock);
        log.info("[分布式事务] 库存扣减完成, 剩余={}", stockQty - outQty);

        // 3. 本地事务：创建出库记录
        GarmentOutDO out = new GarmentOutDO();
        out.setChengpinbianhao(dto.getChengpinbianhao());
        out.setChengpinmingcheng(insp.getChengpinmingcheng());
        out.setShifouhege(insp.getShifouhege());
        out.setJianyanren(insp.getJianyanren());
        out.setJianyanshijian(insp.getJianyanshijian());
        out.setShuliang(dto.getShuliang());
        out.setChukushijian(LocalDateTime.now());
        out.setChukuquxiang(dto.getChukuquxiang() != null ? dto.getChukuquxiang() : "订单发货-" + dto.getDingdanbianhao());
        outMapper.insert(out);
        log.info("[分布式事务] 出库记录创建完成, outId={}", out.getId());

        // 4. 远程调用：订单服务更新发货状态
        orderClient.updateShengchanjindu(dto.getDingdanbianhao(), "已发货");
        log.info("[分布式事务] 订单状态更新完成 -> 已发货");

        // 5. 事务提交后：异步发送 RocketMQ 通知司机揽收（如果配置了 RocketMQ）
        // rocketMQTemplate.convertAndSend("garment-outbound-topic", buildOutboundMessage(out, dto));
        // 这里暂用 StreamBridge 方式，若项目没集成则忽略
        if (streamBridge != null) {
            try {
                streamBridge.send("garmentOutbound-out-0",
                        "成衣出库通知: " + dto.getChengpinbianhao() + " 订单: " + dto.getDingdanbianhao());
            } catch (Exception e) {
                log.warn("[分布式事务] RocketMQ 通知发送失败（非事务核心，不影响主流程）: {}", e.getMessage());
            }
        }

        log.info("[分布式事务] 成衣出库完成 ✅, outId={}", out.getId());
        return out;
    }

    // ==================== DTO 转换 ====================

    private GarmentStockDTO toStockDTO(GarmentStockDO o) {
        GarmentStockDTO d = new GarmentStockDTO();
        d.setId(o.getId());
        d.setChengpinbianhao(o.getChengpinbianhao());
        d.setChengpinmingcheng(o.getChengpinmingcheng());
        d.setShifouhege(o.getShifouhege());
        d.setJianyanren(o.getJianyanren());
        d.setShuliang(o.getShuliang());
        return d;
    }

    private GarmentOutDTO toOutDTO(GarmentOutDO o) {
        GarmentOutDTO d = new GarmentOutDTO();
        d.setId(o.getId());
        d.setChengpinbianhao(o.getChengpinbianhao());
        d.setChengpinmingcheng(o.getChengpinmingcheng());
        d.setShuliang(o.getShuliang());
        d.setChukushijian(o.getChukushijian());
        d.setChukuquxiang(o.getChukuquxiang());
        return d;
    }
}
