package com.cartesting.cakegame;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ViewSwitcher {

    private static Map<String, Parent> cache = new HashMap<>();

    private static Scene scene;

    public static void setScene(Scene scene) {ViewSwitcher.scene = scene;}

    /**
     * The method for switch scene
     * @param view is name of fxml-file
     */
    public static void switchTo(String view) {
        if(scene == null){
            return;
        }
        try {
            Parent root;
            if(cache.containsKey(view)){
                root = cache.get(view);
            } else {
                root = FXMLLoader.load(
                        Objects.requireNonNull(ViewSwitcher.class.getResource(view))
                );

                cache.put(view, root);
            }

            scene.setRoot(root);
        } catch (IOException e) {
            System.out.println("ERROR with FXML files");;
        }
    }
}
