package com.example.MeshFlowChatDemo.service;

import com.example.MeshFlowChatDemo.model.Chat;

import java.util.List;

public interface IMainService {

    List<Chat> findAllExceptLast();
    String lastMessage();
    void saveMessage(String message);
}
