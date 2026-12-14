package com.garment.notification.service;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.notification.entity.dto.NewsDTO;

public interface NotificationService {
    R<PageResult<NewsDTO>> newsPage(PageQuery q);
    R<NewsDTO> getNewsById(Long id);
    R<Long> createNews(NewsDTO dto);
    R<Void> updateNews(NewsDTO dto);
    R<Void> deleteNews(Long id);
    R<Void> sendMessage(String target, String title, String content);
}
