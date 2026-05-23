package com.cartesting.cakegame;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class HelloApplication extends Application {

    static GameState gameState = GameState.GAME;
    static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(new Pane());
        stage.setTitle("Cake!");
        ViewSwitcher.setScene(scene);
        ViewSwitcher.switchTo("hello-view.fxml");
        stage.setScene(scene);
        stage.initStyle(StageStyle.UNDECORATED);

        /*FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        scene = new Scene(fxmlLoader.load(), 900, 550);
        stage.setTitle("Cake!");
        stage.setScene(scene);*/

        stage.show();

        /*AnimationTimer t = new AnimationTimer() {
            @Override
            public void handle(long l) {
                scene.setOnKeyPressed(e -> {
                    System.out.println("PRESSSSSS");
                });
            }
        };
        t.start();*/
    }
}
