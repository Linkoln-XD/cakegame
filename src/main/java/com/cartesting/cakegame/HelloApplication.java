package com.cartesting.cakegame;

import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;
import java.util.Vector;

public class HelloApplication extends Application {

    static GameState gameState = GameState.GAME;
    public static Scene scene;
    public static Hero heroc;
    private boolean isPressedF;
    public static boolean isPaused = false;
    public static DBTools db = new DBTools();

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(new Pane());
        stage.setTitle("Cake!");
        ViewSwitcher.setScene(scene);
        ViewSwitcher.switchTo("hello-view.fxml");
        stage.setScene(scene);
        stage.initStyle(StageStyle.UNDECORATED);
        initialize();
        stage.show();



    }

    AnimationTimer timer = new AnimationTimer() {
        @Override
        public void handle(long l) {
            scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
                if(event.getCode() == KeyCode.A && HelloApplication.gameState == GameState.GAME) {
                    heroc.setLeft(true);

                }
                if(event.getCode() == KeyCode.D && HelloApplication.gameState == GameState.GAME) {
                    heroc.setRight(true);

                }

                if(event.getCode() == KeyCode.F && HelloApplication.gameState == GameState.GAME && !isPressedF) {
                    System.out.println("F press");
                    isPressedF = true;
                    heroc.setActions(true);
                }

                if(event.getCode() == KeyCode.C && HelloApplication.gameState == GameState.GAME) {
                    System.out.println("Trash");
                    heroc.setCake(new Cake(CakeType.NONE));
                }

            });

            scene.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
                if(event.getCode() == KeyCode.A && HelloApplication.gameState == GameState.GAME) {
                    heroc.setLeft(false);

                }
                if(event.getCode() == KeyCode.D && HelloApplication.gameState == GameState.GAME) {
                    heroc.setRight(false);

                }
                if(event.getCode() == KeyCode.F && HelloApplication.gameState == GameState.GAME && isPressedF) {
                    isPressedF = false;
                    System.out.println("F release");
                    heroc.setActions(false);
                }
                if(event.getCode() == KeyCode.ESCAPE && !isPaused){
                    PauseTransition p = new PauseTransition(Duration.seconds(0.3));
                    p.setOnFinished(e -> {
                        isPaused = true;
                        ViewSwitcher.switchTo("pause-view.fxml");
                    });
                    p.play();
                } else if (event.getCode() == KeyCode.ESCAPE && isPaused) {
                    PauseTransition p = new PauseTransition(Duration.seconds(0.3));
                    p.setOnFinished(e -> {
                        ViewSwitcher.switchTo("hello-view.fxml");
                        isPaused = false;
                    });
                    p.play();
                }
            });

        }
    };

    /**
     * Initialize a hero and timer
     */
    private void initialize(){
        heroc = new Hero();
        timer.start();
    }
}


