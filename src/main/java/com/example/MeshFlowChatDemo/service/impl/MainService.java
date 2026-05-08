package com.example.MeshFlowChatDemo.service.impl;

import com.example.MeshFlowChatDemo.model.Chat;
import com.example.MeshFlowChatDemo.repository.MainRepository;
import com.example.MeshFlowChatDemo.service.IMainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MainService implements IMainService {
    private final MainRepository REPOSITORY;

    @Override
    public List<Chat> findAllExceptLast() {
        return REPOSITORY.findAll();
    }

    @Override
    public String lastMessage() {
        Chat chat = REPOSITORY.findFirstByOrderByIdDesc();
        return (chat != null) ? chat.getOutMessage() : "";
    }

    @Override
    public void saveMessage(String message) {
        REPOSITORY.save(new Chat(message));
    }
}
