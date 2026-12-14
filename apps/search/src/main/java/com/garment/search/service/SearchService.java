package com.garment.search.service;

import com.garment.common.core.result.R;
import java.util.List;
import java.util.Map;

/**
 * 搜索聚合服务接口
 */
public interface SearchService {
    R<List<Map<String, Object>>> search(String keyword, String index, int page, int size);
    R<Void> syncAll();
    R<Long> count(String index);
}
