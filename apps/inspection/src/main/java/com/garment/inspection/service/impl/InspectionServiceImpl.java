package com.garment.inspection.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.inspection.entity.do.InspectionDO;
import com.garment.inspection.entity.dto.InspectionDTO;
import com.garment.inspection.mapper.InspectionMapper;
import com.garment.inspection.service.InspectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InspectionServiceImpl implements InspectionService {

    private final InspectionMapper inspectionMapper;

    @Override
    public R<PageResult<InspectionDTO>> page(PageQuery q) {
        Page<InspectionDO> page = new Page<>(q.getPageNum(), q.getPageSize());
        IPage<InspectionDO> result = inspectionMapper.selectPage(page, new LambdaQueryWrapper<>());
        List<InspectionDTO> records = result.getRecords().stream().map(this::toDTO).collect(Collectors.toList());
        return R.ok(new PageResult<>(result.getTotal(), q.getPageNum(), q.getPageSize(), records));
    }

    @Override
    public R<InspectionDTO> getById(Long id) {
        InspectionDO entity = inspectionMapper.selectById(id);
        return entity != null ? R.ok(toDTO(entity)) : R.ok();
    }

    @Override
    public R<Long> create(InspectionDTO dto) {
        InspectionDO entity = new InspectionDO();
        entity.setChengpinbianhao(dto.getChengpinbianhao());
        entity.setChengpinmingcheng(dto.getChengpinmingcheng());
        entity.setKuanshishifoufuheyangyi(dto.getKuanshishifoufuheyangyi());
        entity.setChicunguigefuheyaoqiu(dto.getChicunguigefuheyaoqiu());
        entity.setFengheshifouguizhengpingfu(dto.getFengheshifouguizhengpingfu());
        entity.setMianliaoshifouyouhuai(dto.getMianliaoshifouyouhuai());
        entity.setXiantoushifouxiujing(dto.getXiantoushifouxiujing());
        entity.setShifouhege(dto.getShifouhege());
        entity.setJianyanshijian(dto.getJianyanshijian() != null ? dto.getJianyanshijian() : LocalDateTime.now());
        entity.setJianyanren(dto.getJianyanren());
        inspectionMapper.insert(entity);
        return R.ok(entity.getId());
    }

    @Override
    public R<Void> update(InspectionDTO dto) {
        InspectionDO entity = inspectionMapper.selectById(dto.getId());
        if (entity == null) {
            return R.fail("检验记录不存在: " + dto.getId());
        }
        entity.setShifouhege(dto.getShifouhege());
        entity.setJianyanshijian(dto.getJianyanshijian());
        entity.setJianyanren(dto.getJianyanren());
        inspectionMapper.updateById(entity);
        return R.ok();
    }

    @Override
    public R<Void> delete(Long id) {
        inspectionMapper.deleteById(id);
        return R.ok();
    }

    @Override
    public R<InspectionDTO> findByChengpinbianhao(String chengpinbianhao) {
        InspectionDO entity = inspectionMapper.selectOne(
                new LambdaQueryWrapper<InspectionDO>()
                        .eq(InspectionDO::getChengpinbianhao, chengpinbianhao)
                        .last("LIMIT 1")
        );
        return entity != null ? R.ok(toDTO(entity)) : R.ok();
    }

    @Override
    public R<Boolean> checkQualified(String chengpinbianhao) {
        InspectionDO entity = inspectionMapper.selectOne(
                new LambdaQueryWrapper<InspectionDO>()
                        .eq(InspectionDO::getChengpinbianhao, chengpinbianhao)
                        .last("LIMIT 1")
        );
        boolean qualified = entity != null && "合格".equals(entity.getShifouhege());
        return R.ok(qualified);
    }

    private InspectionDTO toDTO(InspectionDO o) {
        InspectionDTO d = new InspectionDTO();
        d.setId(o.getId());
        d.setChengpinbianhao(o.getChengpinbianhao());
        d.setChengpinmingcheng(o.getChengpinmingcheng());
        d.setKuanshishifoufuheyangyi(o.getKuanshishifoufuheyangyi());
        d.setChicunguigefuheyaoqiu(o.getChicunguigefuheyaoqiu());
        d.setFengheshifouguizhengpingfu(o.getFengheshifouguizhengpingfu());
        d.setMianliaoshifouyouhuai(o.getMianliaoshifouyouhuai());
        d.setXiantoushifouxiujing(o.getXiantoushifouxiujing());
        d.setShifouhege(o.getShifouhege());
        d.setJianyanshijian(o.getJianyanshijian());
        d.setJianyanren(o.getJianyanren());
        return d;
    }
}
