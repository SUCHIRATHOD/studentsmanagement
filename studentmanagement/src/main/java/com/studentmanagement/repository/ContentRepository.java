package com.studentmanagement.repository;

import com.studentmanagement.model.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContentRepository extends JpaRepository<Content, Long> {
    List<Content> findByTrainerId(Long trainerId);
    List<Content> findAllByOrderByCreatedAtDesc();
}
