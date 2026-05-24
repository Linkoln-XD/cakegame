package com.cartesting.cakegame;

import javafx.scene.image.Image;

import java.util.Objects;

public enum CakeType {
    NONE(0, new Image(
            // Для NONE картинка тортика такая же, как для красного. Это важно!!!
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/cake.png")))),
    YELLOW(10, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/cakeY.png")))),
    RED(15, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/cake.png")))),
    BLUE(5, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/cakeB.png")))),
    PINK(50, new Image(
            Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/Supcake.png"))));

    private final int score;
    private final Image cakeImg;

    CakeType(int score, Image cakeImg)
    {
        this.score = score;
        this.cakeImg = cakeImg;
    }

    /**
     * Method for get a value of score
     * @return value of score - integer
     */
    public int getScore() {return score;}

    /**
     * Method for get an image of cake
     * @return image of cake - Image
     */
    public Image getCakeImg() {return cakeImg;}
}
