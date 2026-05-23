package com.cartesting.cakegame;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;

public class HelloController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private AnchorPane anchor;

    @FXML
    private ImageView background;

    @FXML
    private ImageView hero;

    @FXML
    private ImageView mob;

    private Hero heroc;


    @FXML
    void initialize() {
        System.out.println("INITTTT");
        heroc = new Hero();
        tahStart();
    }

    AnimationTimer tah = new AnimationTimer() {
        @Override
        public void handle(long l) {
            if(heroc.isLeft() && hero.getLayoutX() > 20f){
                hero.setLayoutX(hero.getLayoutX() - heroc.getSpeed());
            }
            if(heroc.isRight() && hero.getLayoutX() < 800f){
                hero.setLayoutX(hero.getLayoutX() + heroc.getSpeed());
            }
        }
    };

    AnimationTimer heroMoves = new AnimationTimer() {
        @Override
        public void handle(long l) {
            HelloApplication.scene.setOnKeyPressed(e -> {
                if(e.getCode() == KeyCode.A && HelloApplication.gameState == GameState.GAME) {
                    System.out.println("LH");
                    heroc.setLeft(true);
                }
                if(e.getCode() == KeyCode.D && HelloApplication.gameState == GameState.GAME) {
                    System.out.println("RH");
                    heroc.setRight(true);
                }
            });

            HelloApplication.scene.setOnKeyReleased(e -> {
                if(e.getCode() == KeyCode.A && HelloApplication.gameState == GameState.GAME) {
                    heroc.setLeft(false);
                }
                if(e.getCode() == KeyCode.D && HelloApplication.gameState == GameState.GAME) {
                    heroc.setRight(false);
                }
            });

            HelloApplication.scene.setOnKeyPressed(e -> {
                if(e.getCode() == KeyCode.F && HelloApplication.gameState == GameState.GAME) {
                    System.out.println("FH");
                    heroc.setActions(true);
                }
            });

            HelloApplication.scene.setOnKeyReleased(e -> {
                if(e.getCode() == KeyCode.F && HelloApplication.gameState == GameState.GAME) {
                    heroc.setActions(false);
                }
            });
        }
    };


    private void tahStart(){
        heroMoves.start();
        tah.start();
        System.out.println("tahst");
    }


}
