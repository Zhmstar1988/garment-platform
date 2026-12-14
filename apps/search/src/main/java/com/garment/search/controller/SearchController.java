package com.garment.search.controller;

import com.garment.common.core.result.R;
import com.garment.search.service.SearchService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
@Tag(name = "数据搜索")
public class SearchController {
    private final SearchService searchService;

    @GetMapping
    public R<List<Map<String, Object>>> search(
            @RequestParam String keyword,
            @RequestParam(required = false) String index,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int size) {
        return searchService.search(keyword, index, page, size);
    }

    @PostMapping("/sync")
    public R<Void> sync() { return searchService.syncAll(); }

    @GetMapping("/count")
    public R<Long> count(@RequestParam String index) { return searchService.count(index); }
}
