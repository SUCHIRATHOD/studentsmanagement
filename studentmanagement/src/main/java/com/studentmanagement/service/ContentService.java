package com.studentmanagement.service;

import com.studentmanagement.model.Content;
import com.studentmanagement.repository.ContentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ContentService {

    @Autowired
    private ContentRepository contentRepository;

    public Content saveContent(Content content) {
        return contentRepository.save(content);
    }

    public List<Content> getAllContents() {
        return contentRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Content> getContentsByTrainer(Long trainerId) {
        return contentRepository.findByTrainerId(trainerId);
    }
    
    public long getTotalContent() {
        return contentRepository.count();
    }
}
