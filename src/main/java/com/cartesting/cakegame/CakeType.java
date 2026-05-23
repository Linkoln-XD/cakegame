package com.cartesting.cakegame;

import javafx.scene.image.Image;

import java.util.Objects;

public enum CakeType {
    NONE(0, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/")))),
    YELLOW(10, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/")))),
    RED(15, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/")))),
    BLUE(5, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/")))),
    PINK(50, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/"))));

    private final int score;
    private final Image cakeImg;

    CakeType(int score, Image cakeImg)
    {
        this.score = score;
        this.cakeImg = cakeImg;
    }

    public int getScore() {return score;}
    public Image getCakeImg() {return cakeImg;}
}
