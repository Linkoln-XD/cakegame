package com.cartesting.cakegame;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class EndController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label nsc;

    @FXML
    private Label rsc;

    @FXML
    private Button exb;

    @FXML
    void initialize() {
        nsc.setText(String.valueOf(HelloController.vscore));
        rsc.setText(String.valueOf(DBTools.getScore()));
        checkClose.start();
    }

    AnimationTimer checkClose = new AnimationTimer() {
        @Override
        public void handle(long l) {
            exb.setOnMouseClicked(e -> {
                System.exit(0);
            });
        }
    };


}

