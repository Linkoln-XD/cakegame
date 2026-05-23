package com.cartesting.cakegame;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

import java.util.Objects;

public class Hero {
    // Поля
    private Image heroImg;
    private Image [] heroCdr;
    private boolean right, left;
    private Cake cake;
    private int speed;
    private boolean actions;

    // Геттеры сеттеры
    public Image getHeroImg() {
        return heroImg;
    }

    public void setHeroImg(Image heroImg) {
        this.heroImg = heroImg;
    }

    public Image[] getHeroCdr() {
        return heroCdr;
    }

    public void setHeroCdr(Image[] heroCdr) {
        this.heroCdr = heroCdr;
    }

    public boolean isRight() {
        return right;
    }

    public void setRight(boolean right) {
        this.right = right;
    }

    public boolean isLeft() {
        return left;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public Cake getCake() {
        return cake;
    }

    public void setCake(Cake cake) {
        this.cake = cake;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    // Конструктор

    Hero() {
        System.out.println("conh");
        setUp();}

    // Методы

    /*private void setUpMove(){
        AnimationTimer move = new AnimationTimer() {
            @Override
            public void handle(long l) {
                HelloApplication.scene.setOnKeyPressed(e -> {
                    if(e.getCode() == KeyCode.A && HelloApplication.gameState == GameState.GAME) {
                        System.out.println("LH");
                        setLeft(true);
                        left = true;
                    }
                    if(e.getCode() == KeyCode.D && HelloApplication.gameState == GameState.GAME) {
                        System.out.println("RH");
                        right = true;
                    }
                });

                HelloApplication.scene.setOnKeyReleased(e -> {
                    if(e.getCode() == KeyCode.A && HelloApplication.gameState == GameState.GAME) {
                        setLeft(false);
                        left = false;
                    }
                    if(e.getCode() == KeyCode.D && HelloApplication.gameState == GameState.GAME) {
                        right = false;
                    }
                });
            }
        };
        System.out.println("Mvsu");
        move.start();
    }

    private void setUpAction(){
        AnimationTimer action = new AnimationTimer() {
            @Override
            public void handle(long l) {
                HelloApplication.scene.setOnKeyPressed(e -> {
                    if(e.getCode() == KeyCode.F && HelloApplication.gameState == GameState.GAME) {
                        actions = true;
                    }
                });

                HelloApplication.scene.setOnKeyReleased(e -> {
                    if(e.getCode() == KeyCode.F && HelloApplication.gameState == GameState.GAME) {
                        actions = false;
                    }
                });
            }
        };
        System.out.println("Actsu");
        action.start();
        System.out.println("Actsu");
    }*/

    private void setUp(){
        System.out.println("suh");
        /*setUpMove();
        setUpAction();*/
        this.heroImg = new Image(Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/PlayerBase64TRIMmil.png")));
        System.out.println("suh");
        this.speed = 4;
    }

    public boolean isActions() {
        return actions;
    }

    public void setActions(boolean actions) {
        this.actions = actions;
    }
}
