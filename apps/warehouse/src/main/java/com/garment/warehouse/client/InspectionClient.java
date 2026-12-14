package com.garment.warehouse.client;

import com.garment.common.core.result.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 检验服务 Feign Client - 远程调用 inspection-service
 */
@FeignClient(name = "inspection-service", path = "/inspection")
public interface InspectionClient {

    /**
     * 根据成品编号查询检验记录
     */
    @GetMapping("/chengpinbianhao/{chengpinbianhao}")
    R<InspectionResp> findByChengpinbianhao(@PathVariable("chengpinbianhao") String chengpinbianhao);

    /**
     * 检查成品是否检验合格
     */
    @GetMapping("/check-qualified")
    R<Boolean> checkQualified(@RequestParam("chengpinbianhao") String chengpinbianhao);

    /**
     * 检验响应 DTO
     */
    @lombok.Data
    class InspectionResp {
        private Long id;
        private String chengpinbianhao;
        private String chengpinmingcheng;
        private String shifouhege;  // "合格" / "不合格"
        private String jianyanren;
        private java.time.LocalDateTime jianyanshijian;
    }
}
