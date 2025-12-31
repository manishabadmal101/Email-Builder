package com.builder.emailBuilder.repository;

import com.builder.emailBuilder.entity.EmailQueue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailQueueRepository
        extends JpaRepository<EmailQueue, Long> {

    List<EmailQueue> findTop10ByStatusOrderByCreatedAt(String status);

}
