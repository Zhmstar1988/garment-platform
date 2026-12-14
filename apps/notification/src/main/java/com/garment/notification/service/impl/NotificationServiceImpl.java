package com.garment.notification.service.impl;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.notification.entity.dto.NewsDTO;
import com.garment.notification.service.NotificationService;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class NotificationServiceImpl implements NotificationService {
    @Override public R<PageResult<NewsDTO>> newsPage(PageQuery q) { return R.ok(new PageResult<>(0, q.getPageNum(), q.getPageSize(), Collections.emptyList())); }
    @Override public R<NewsDTO> getNewsById(Long id) { return R.ok(); }
    @Override public R<Long> createNews(NewsDTO dto) { return R.ok(1L); }
    @Override public R<Void> updateNews(NewsDTO dto) { return R.ok(); }
    @Override public R<Void> deleteNews(Long id) { return R.ok(); }
    @Override public R<Void> sendMessage(String target, String title, String content) { return R.ok(); }
}
