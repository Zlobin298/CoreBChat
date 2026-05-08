package com.example.MeshFlowChatDemo.repository;

import com.example.MeshFlowChatDemo.model.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MainRepository extends JpaRepository<Chat, Long> {
    Chat findFirstByOrderByIdDesc();
}
