package com.example.MeshFlowChatDemo.controller;

import com.example.MeshFlowChatDemo.model.Chat;
import com.example.MeshFlowChatDemo.service.IMainService;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MainController {
    private final IMainService SERVICE;

    @FXML
    private TextField inputUser;

    @FXML
    private ListView<String> outputMessage;

    @FXML
    private Button pushMessage;

    @FXML
    public void initialize() {
        List<Chat> arrMessage = SERVICE.findAllExceptLast();
        for (Chat chat : arrMessage)
            outputMessage.getItems().add(chat.getOutMessage());


        pushMessage.setOnAction(e -> {
            String text = inputUser.getText();

            if (text != null && !text.trim().isEmpty()) {
                SERVICE.saveMessage(text);
                outputMessage.getItems().add(text);

                inputUser.clear();
            }
        });
    }
}

