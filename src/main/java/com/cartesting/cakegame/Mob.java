package com.cartesting.cakegame;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;

import java.util.Objects;

public class Mob {

    private Cake wish;

    private MobMoodType happyFactor;

    private Image mobImg;

    private Image [] cdr;

    public Cake getWish() {
        return wish;
    }

    public void setWish(Cake wish) {
        this.wish = wish;
    }

    public MobMoodType getHappyFactor() {
        return happyFactor;
    }

    public void setHappyFactor(MobMoodType happyFactor) {
        this.happyFactor = happyFactor;
    }

    public Image getMobImg() {
        return mobImg;
    }

    public void setMobImg(Image mobImg) {
        this.mobImg = mobImg;
    }

    public Image[] getCdr() {
        return cdr;
    }

    public void setCdr(Image[] cdr) {
        this.cdr = cdr;
    }

    Mob(){
        setUpCdr();
        this.happyFactor = MobMoodType.NORMAL;
        this.wish = new Cake(CakeType.NONE);
        cdrs.start();
    }

    /**
     * Timer for change a mob sprite
     */
    AnimationTimer cdrs = new AnimationTimer() {
        @Override
        public void handle(long l) {
            if(getHappyFactor().equals(MobMoodType.NORMAL)){
                setMobImg(getCdr()[0]);
            } else if (getHappyFactor().equals(MobMoodType.HAPPY)) {
                setMobImg(getCdr()[1]);
            } else if (getHappyFactor().equals(MobMoodType.SAD)) {
                setMobImg(getCdr()[2]);
            }
        }
    };

    /**
     * Method for make a wish
     * @param c - Type a cake for make a wish
     */
    public void makeWish(CakeType c) {
        this.wish = new Cake(c);
    }

    /**
     * Method for set up mob sprites
     */
    private void setUpCdr(){
        cdr = new Image[3];

        cdr[0] = new Image(Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/mob.png")));
        cdr[1] = new Image(Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/mob1.png")));
        cdr[2] = new Image(Objects.requireNonNull(CakeType.class.getResourceAsStream("/img/mob2.png")));
    }
}
