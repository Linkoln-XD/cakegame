package com.cartesting.cakegame;

import java.net.URL;
import java.util.Arrays;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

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

    @FXML
    private ImageView mob1;

    @FXML
    private ImageView mob2;

    @FXML
    private ImageView spawn;

    @FXML
    private ImageView cakeSP;

    @FXML
    private ImageView wh1;

    @FXML
    private ImageView wh2;

    @FXML
    private ImageView wh3;

    @FXML
    private Label timer;


    @FXML
    private Label score;

    private Cake cakeOnSp;
    private Mob mobc1;
    private Mob mobc2;
    private Mob mobc3;

    public static int vscore = 0;
    private Timeline timerTimeline;
    private int timeSeconds = 60;
    private boolean isTimerRunning = false;
    private double[] dxs = new double[3];

    @FXML
    void initialize() {
        System.out.println("INIT");
        HelloApplication.heroc = new Hero();
        mobc1 = new Mob();
        mobc2 = new Mob();
        mobc3 = new Mob();
        mobs.start();
        cakeSpawner.start();
        cakeTakerSP.start();
        dx.start();
        givingCakes.start();
        tahStart();

        startGameTimer();
        paused.start();
    }

    /**
     * Timer for processing a giving cakes
     */
    AnimationTimer givingCakes = new AnimationTimer() {
        @Override
        public void handle(long l) {
            // Первый моб
            if (hero.getBoundsInParent().intersects(mob.getBoundsInParent()) && Arrays.stream(dxs).boxed().collect(Collectors.toList()).indexOf(Arrays.stream(dxs).min().orElseThrow()) == 0){
                //System.out.println("Ты ближе к ПЕРВОМУ");
                if(HelloApplication.heroc.isActions() && !HelloApplication.heroc.getCake().getCakeType().equals(CakeType.NONE)){
                    //System.out.println("Отдаёшь ПЕРВОМУ");
                    HelloApplication.heroc.setActions(false);
                    if(mobc1.getWish().getCakeType().equals(HelloApplication.heroc.getCake().getCakeType()) || HelloApplication.heroc.getCake().getCakeType().equals(CakeType.PINK)){
                        // Если дали правильный торт
                        vscore += HelloApplication.heroc.getCake().getCakeType().getScore();
                        score.setText(String.valueOf(vscore));
                        //System.out.println("Дал правильный ПЕРВОМУ");
                        mobc1.setHappyFactor(MobMoodType.HAPPY);
                        mobc1.setWish(new Cake(CakeType.NONE));
                        HelloApplication.heroc.setCake(new Cake(CakeType.NONE));
                        PauseTransition pause = new PauseTransition(Duration.seconds(1));
                        wh1.setVisible(false);
                        pause.setOnFinished(e -> {
                            mobc1.setHappyFactor(MobMoodType.NORMAL);
                        });
                        pause.play();
                    } else {
                        // Если дали неправильный торт
                        vscore -= 5;
                        score.setText(String.valueOf(vscore));
                        Cake c = mobc1.getWish();
                        //System.out.println("Дал неправильный ПЕРВОМУ");
                        mobc1.setHappyFactor(MobMoodType.SAD);
                        HelloApplication.heroc.setCake(new Cake(CakeType.NONE));
                        PauseTransition pause = new PauseTransition(Duration.seconds(1));
                        HelloApplication.heroc.setSpeed(2);
                        wh1.setVisible(false);
                        pause.setOnFinished(e -> {
                            mobc1.setWish(c);
                            mobc1.setHappyFactor(MobMoodType.NORMAL);
                            HelloApplication.heroc.setSpeed(4);
                        });
                        pause.play();
                    }
                }

            }

            // Второй моб
            if (hero.getBoundsInParent().intersects(mob1.getBoundsInParent()) && Arrays.stream(dxs).boxed().collect(Collectors.toList()).indexOf(Arrays.stream(dxs).min().orElseThrow()) == 1){
                //System.out.println("Ты ближе ко ВТОРОМУ");
                if(HelloApplication.heroc.isActions() && !HelloApplication.heroc.getCake().getCakeType().equals(CakeType.NONE)){
                    //System.out.println("Отдаёшь ВТОРОМУ");
                    HelloApplication.heroc.setActions(false);
                    if(mobc2.getWish().getCakeType().equals(HelloApplication.heroc.getCake().getCakeType()) || HelloApplication.heroc.getCake().getCakeType().equals(CakeType.PINK)){
                        // Если дали правильный торт
                        vscore += HelloApplication.heroc.getCake().getCakeType().getScore();
                        score.setText(String.valueOf(vscore));
                        //System.out.println("Дал правильный ВТОРОМУ");
                        mobc2.setHappyFactor(MobMoodType.HAPPY);
                        mobc2.setWish(new Cake(CakeType.NONE));
                        HelloApplication.heroc.setCake(new Cake(CakeType.NONE));
                        PauseTransition pause = new PauseTransition(Duration.seconds(1));
                        wh2.setVisible(false);
                        pause.setOnFinished(e -> {
                            mobc2.setHappyFactor(MobMoodType.NORMAL);
                        });
                        pause.play();
                    } else {
                        // Если дали неправильный торт
                        vscore -= 5;
                        score.setText(String.valueOf(vscore));
                        Cake c = mobc2.getWish();
                        //System.out.println("Дал неправильный ВТОРОМУ");
                        mobc2.setHappyFactor(MobMoodType.SAD);
                        HelloApplication.heroc.setCake(new Cake(CakeType.NONE));
                        PauseTransition pause = new PauseTransition(Duration.seconds(1));
                        HelloApplication.heroc.setSpeed(2);

                        wh2.setVisible(false);
                        pause.setOnFinished(e -> {
                            mobc2.setWish(c);
                            mobc2.setHappyFactor(MobMoodType.NORMAL);
                            HelloApplication.heroc.setSpeed(4);

                        });
                        pause.play();
                    }
                }

            }

            // Третий моб
            if (hero.getBoundsInParent().intersects(mob2.getBoundsInParent()) && Arrays.stream(dxs).boxed().collect(Collectors.toList()).indexOf(Arrays.stream(dxs).min().orElseThrow()) == 2){
                //System.out.println("Ты ближе к ТРЕТЬЕМУ");
                if(HelloApplication.heroc.isActions() && !HelloApplication.heroc.getCake().getCakeType().equals(CakeType.NONE)){
                    //System.out.println("Отдаёшь ТРЕТЬЕМУ");
                    HelloApplication.heroc.setActions(false);
                    if(mobc3.getWish().getCakeType().equals(HelloApplication.heroc.getCake().getCakeType()) || HelloApplication.heroc.getCake().getCakeType().equals(CakeType.PINK)){
                        // Если дали правильный торт
                        vscore += HelloApplication.heroc.getCake().getCakeType().getScore();
                        score.setText(String.valueOf(vscore));
                        //System.out.println("Дал правильный ТРЕТЬЕМУ");
                        mobc3.setHappyFactor(MobMoodType.HAPPY);
                        mobc3.setWish(new Cake(CakeType.NONE));
                        HelloApplication.heroc.setCake(new Cake(CakeType.NONE));
                        PauseTransition pause = new PauseTransition(Duration.seconds(1));
                        wh3.setVisible(false);
                        pause.setOnFinished(e -> {
                            mobc3.setHappyFactor(MobMoodType.NORMAL);
                        });
                        pause.play();
                    } else {
                        // Если дали неправильный торт
                        vscore -= 5;
                        score.setText(String.valueOf(vscore));
                        Cake c = mobc3.getWish();
                        //System.out.println("Дал неправильный ТРЕТЬЕМУ");
                        mobc3.setHappyFactor(MobMoodType.SAD);
                        HelloApplication.heroc.setCake(new Cake(CakeType.NONE));
                        PauseTransition pause = new PauseTransition(Duration.seconds(1));
                        HelloApplication.heroc.setSpeed(2);

                        wh3.setVisible(false);
                        pause.setOnFinished(e -> {
                            mobc3.setWish(c);
                            mobc3.setHappyFactor(MobMoodType.NORMAL);
                            HelloApplication.heroc.setSpeed(4);

                        });
                        pause.play();
                    }
                }

            }
        }
    };

    /**
     * Timer for processing a makes wishes
     */
    AnimationTimer mobs = new AnimationTimer() {
        @Override
        public void handle(long l) {

            // Первый моб
            if(mobc1.getHappyFactor().equals(MobMoodType.HAPPY) || mobc1.getHappyFactor().equals(MobMoodType.SAD)){
                wh1.setVisible(false);
                mob.setImage(mobc1.getMobImg());
            } else
            if (mobc1.getWish().getCakeType().equals(CakeType.NONE)) {
                wh1.setVisible(false);
                mob.setImage(mobc1.getMobImg());
                mobc1.makeWish(getRandomCakeWH());
                wh1.setImage(mobc1.getWish().getCakeType().getCakeImg());
            } else {
                wh1.setImage(mobc1.getWish().getCakeType().getCakeImg());
                wh1.setVisible(true);
                mob.setImage(mobc1.getMobImg());
            }

            // Второй моб
            if(mobc2.getHappyFactor().equals(MobMoodType.HAPPY) || mobc2.getHappyFactor().equals(MobMoodType.SAD)){
                wh2.setVisible(false);
                mob1.setImage(mobc2.getMobImg());
            } else
            if (mobc2.getWish().getCakeType().equals(CakeType.NONE)) {
                wh2.setVisible(false);
                mob1.setImage(mobc2.getMobImg());
                mobc2.makeWish(getRandomCakeWH());
                wh2.setImage(mobc2.getWish().getCakeType().getCakeImg());

            } else {
                wh2.setImage(mobc2.getWish().getCakeType().getCakeImg());
                wh2.setVisible(true);
                mob1.setImage(mobc2.getMobImg());
            }

            // Третий моб
            if(mobc3.getHappyFactor().equals(MobMoodType.HAPPY) || mobc3.getHappyFactor().equals(MobMoodType.SAD)){
                wh3.setVisible(false);
                mob2.setImage(mobc3.getMobImg());
            } else
            if (mobc3.getWish().getCakeType().equals(CakeType.NONE)) {
                wh3.setVisible(false);
                mob2.setImage(mobc3.getMobImg());
                mobc3.makeWish(getRandomCakeWH());
                wh3.setImage(mobc3.getWish().getCakeType().getCakeImg());

            } else {
                wh3.setImage(mobc3.getWish().getCakeType().getCakeImg());
                wh3.setVisible(true);
                mob2.setImage(mobc3.getMobImg());
            }
        }
    };

    /**
     * Timer for calculate a delta-x value for hero and mobs
     */
    AnimationTimer dx = new AnimationTimer() {
        @Override
        public void handle(long l) {
            dxs[0] = Math.abs(hero.getLayoutX() - mob.getLayoutX());
            dxs[1] = Math.abs(hero.getLayoutX() - mob1.getLayoutX());
            dxs[2] = Math.abs(hero.getLayoutX() - mob2.getLayoutX());
        }
    };

    /**
     * Times for processing a hero moves
     */
    AnimationTimer tah = new AnimationTimer() {
        @Override
        public void handle(long l) {
            if(HelloApplication.heroc.isLeft() && hero.getLayoutX() > 20f){
                hero.setScaleX(-1);
                hero.setLayoutX(hero.getLayoutX() - HelloApplication.heroc.getSpeed());
            }
            if(HelloApplication.heroc.isRight() && hero.getLayoutX() < 620f){
                hero.setScaleX(+1);
                hero.setLayoutX(hero.getLayoutX() + HelloApplication.heroc.getSpeed());
            }
        }
    };

    /**
     * Timer for processing a cake spawn
     */
    AnimationTimer cakeSpawner = new AnimationTimer() {
        @Override
        public void handle(long l) {
            if (!cakeSP.isVisible() && HelloApplication.heroc.getCake().getCakeType().equals(CakeType.NONE)) {
                cakeOnSp = new Cake(getRandomCakeSP());
                if (cakeOnSp.getCakeType().equals(CakeType.NONE)){
                    cakeOnSp = new Cake(CakeType.RED);
                }
                cakeSP.setImage(cakeOnSp.getCakeType().getCakeImg());
                cakeSP.setVisible(true);
            }
        }
    };

    /**
     * Timer for processing a taking cakes from spawn
     */
    AnimationTimer cakeTakerSP = new AnimationTimer() {
        @Override
        public void handle(long l) {
            if(HelloApplication.heroc.getCake().getCakeType() == CakeType.NONE && hero.getBoundsInParent().intersects(spawn.getBoundsInParent()) && HelloApplication.heroc.isActions()) {
                HelloApplication.heroc.setCake(cakeOnSp);
                HelloApplication.heroc.setActions(false);
                cakeSP.setVisible(false);

                System.out.println("Герой взял торт: " + HelloApplication.heroc.getCake().toString());
            }
            hero.setImage(HelloApplication.heroc.getHeroImg());
        }
    };

    /**
     * Function for get a random Cake type for a spawn
     * @return res - CakeType,
     * like CakeType.RED
     */
    private CakeType getRandomCakeSP(){
        CakeType res;
        double i = Math.random();
        if(i < 0.31111111){
            if(!mobc1.getWish().getCakeType().equals(CakeType.NONE)) {
                res = mobc1.getWish().getCakeType();
            } else if(i < 0.151111111){
                res = mobc3.getWish().getCakeType();
            } else {
                res = mobc2.getWish().getCakeType();
            }
        } else if (i < 0.62222222) {
            if(!mobc3.getWish().getCakeType().equals(CakeType.NONE)) {
                res = mobc3.getWish().getCakeType();
            } else if (i < 0.45111111) {
                res = mobc1.getWish().getCakeType();
            } else {
                res = mobc2.getWish().getCakeType();
            }
        } else if (i < 0.93333333) {
            if(!mobc2.getWish().getCakeType().equals(CakeType.NONE)) {
                res = mobc2.getWish().getCakeType();
            } else if (i < 0.752222222) {
                res = mobc1.getWish().getCakeType();
            } else {
                res = mobc3.getWish().getCakeType();
            }
        } else {
            res = CakeType.PINK;
        }
        if(!res.equals(CakeType.NONE)){
            return res;
        }
        return getRandomCakeSP();
    }

    /**
     * Function for get random Cake type for a wish
     * @return type - CakeType,
     * like CakeType.RED
     */
    private CakeType getRandomCakeWH(){
        double i = Math.random();
        if(i < 0.33){
            return CakeType.BLUE;
        } else if (i < 0.66) {
            return CakeType.RED;
        } else {
            return CakeType.YELLOW;
        }
    }

    /**
     * Starting - Timer About Hero
     */
    private void tahStart(){
        tah.start();
    }

    // Таймер

    /**
     * Run a game timer
     */
    private void startGameTimer() {
        if (timerTimeline != null) {
            timerTimeline.stop();
        }

        timeSeconds = 60;
        timer.setText(String.valueOf(timeSeconds));

        timerTimeline = new Timeline();
        KeyFrame keyFrame = new KeyFrame(Duration.seconds(1), event -> {
            if (timeSeconds > 0) {
                timeSeconds--;
                timer.setText(String.valueOf(timeSeconds));

                if (timeSeconds <= 10) {
                    timer.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                }
            }

            if (timeSeconds <= 0) {
                timerTimeline.stop();
                isTimerRunning = false;
                onTimerFinished();
            }
        });

        timerTimeline.getKeyFrames().add(keyFrame);
        timerTimeline.setCycleCount(Timeline.INDEFINITE);
        timerTimeline.play();
        isTimerRunning = true;
    }

    /**
     * Performs the task after finish a timer
     */
    private void onTimerFinished() {
        System.out.println("ВРЕМЯ ВЫШЛО! ИГРА ОКОНЧЕНА!");
        timer.setText("0");
        mobs.stop();
        cakeSpawner.stop();
        cakeTakerSP.stop();
        dx.stop();
        givingCakes.stop();
        tah.stop();

        serialScore();
        DBTools.setScore(vscore);
        ViewSwitcher.switchTo("end-view.fxml");

    }

    /**
     * Timer for processing a paused timer
     */
    AnimationTimer paused = new AnimationTimer() {
        @Override
        public void handle(long l) {
            if(HelloApplication.isPaused){
                pauseTimer();
            } else if (!isTimerRunning) {
                resumeTimer();
            }
        }
    };

    /**
     * Function for a pause timer
     */
    private void pauseTimer() {
        if (timerTimeline != null && isTimerRunning) {
            timerTimeline.pause();
            isTimerRunning = false;
        }
    }
    /**
     * Function for a resume timer
     */
    private void resumeTimer() {
        if (timerTimeline != null && !isTimerRunning && timeSeconds > 0) {
            timerTimeline.play();
            isTimerRunning = true;
        }
    }

    /**
     * Function for serialize a score
     */
    private void serialScore(){
        ScoreSerializer.saveScore(vscore);
    }

}
