package com.garment.search.service.impl;

import com.garment.common.core.result.R;
import com.garment.search.service.SearchService;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class SearchServiceImpl implements SearchService {
    @Override public R<List<Map<String, Object>>> search(String keyword, String index, int page, int size) { return R.ok(Collections.emptyList()); }
    @Override public R<Void> syncAll() { return R.ok(); }
    @Override public R<Long> count(String index) { return R.ok(0L); }
}
