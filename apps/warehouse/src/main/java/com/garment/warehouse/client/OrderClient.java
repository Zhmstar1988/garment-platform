package com.garment.warehouse.client;

import com.garment.common.core.result.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 订单服务 Feign Client - 远程调用 order-service
 */
@FeignClient(name = "order-service", path = "/order")
public interface OrderClient {

    /**
     * 根据订单编号查询订单
     */
    @GetMapping("/dingdanbianhao/{dingdanbianhao}")
    R<OrderResp> getByDingdanbianhao(@PathVariable("dingdanbianhao") String dingdanbianhao);

    /**
     * 更新订单生产进度（发货状态）
     */
    @PutMapping("/update-shengchanjindu")
    R<Void> updateShengchanjindu(@RequestParam("dingdanbianhao") String dingdanbianhao,
                                  @RequestParam("shengchanjindu") String shengchanjindu);

    /**
     * 订单响应 DTO
     */
    @lombok.Data
    class OrderResp {
        private Long id;
        private String dingdanbianhao;
        private String kehuxingming;
        private String shengchanwupin;
        private String shengchanshuliang;
        private String shengchanjindu;
    }
}
