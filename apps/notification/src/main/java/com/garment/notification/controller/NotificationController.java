package com.garment.notification.controller;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.notification.entity.dto.NewsDTO;
import com.garment.notification.service.NotificationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notification")
@RequiredArgsConstructor
@Tag(name = "消息通知")
public class NotificationController {
    private final NotificationService notificationService;

    @GetMapping("/news") public R<PageResult<NewsDTO>> news(PageQuery q) { return notificationService.newsPage(q); }
    @GetMapping("/news/{id}") public R<NewsDTO> getNews(@PathVariable Long id) { return notificationService.getNewsById(id); }
    @PostMapping("/news") public R<Long> createNews(@Valid @RequestBody NewsDTO dto) { return notificationService.createNews(dto); }
    @PutMapping("/news") public R<Void> updateNews(@Valid @RequestBody NewsDTO dto) { return notificationService.updateNews(dto); }
    @DeleteMapping("/news/{id}") public R<Void> deleteNews(@PathVariable Long id) { return notificationService.deleteNews(id); }
    @PostMapping("/send") public R<Void> send(@RequestParam String target, @RequestParam String title, @RequestParam String content) { return notificationService.sendMessage(target, title, content); }
}
