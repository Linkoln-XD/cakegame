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
        setUpImages();
        setUp();
        cdrs.start();
    }

    /**
     * Timer for change a hero sprite
     */
    AnimationTimer cdrs = new AnimationTimer() {
        @Override
        public void handle(long l) {
            if(getCake().getCakeType().equals(CakeType.NONE)){
                setHeroImg(getHeroCdr()[0]);
            } else {
                setHeroImg(getHeroCdr()[1]);
            }
        }
    };

    // Методы

    /**
     * Method for a set up sprites
     */
    private void setUpImages(){
        this.heroImg = new Image(Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/gg.png")));
        this.heroCdr = new Image[2];
        heroCdr[0] = new Image(Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/gg.png")));
        heroCdr[1] = new Image(Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/gg2.png")));
    }

    /**
     * Method for set up hero
     */
    private void setUp(){
        this.cake = new Cake(CakeType.NONE);
        this.speed = 4;
    }

    public boolean isActions() {
        return actions;
    }

    public void setActions(boolean actions) {
        this.actions = actions;
    }
}
