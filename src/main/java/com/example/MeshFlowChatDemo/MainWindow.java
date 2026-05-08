package com.example.MeshFlowChatDemo;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MainWindow extends Application {
    private ConfigurableApplicationContext context;

    @Bean
    public org.springframework.context.support.ResourceBundleMessageSource messageSource() {
        org.springframework.context.support.ResourceBundleMessageSource source = new org.springframework.context.support.ResourceBundleMessageSource();
        source.setBasenames("application");
        source.setDefaultEncoding("UTF-8");
        return source;
    }

    public static void main(String[] args) {
        Application.launch(MainWindow.class, args);
    }

    @Override
    public void init() {
        this.context = new SpringApplicationBuilder()
                .sources(MainWindow.class)
                .run(getParameters().getRaw().toArray(new String[0]));
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("main.fxml"));

        loader.setControllerFactory(context::getBean);

        Parent root = loader.load();
        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("MeshFlow Chat");
        primaryStage.show();
    }

    @Override
    public void stop() {
        this.context.close();
        Platform.exit();
    }
}
