package com.cartesting.cakegame;

import java.io.*;

public class ScoreSerializer {
    private static final String FILE_NAME = "score.ser";

    /**
     * Method for saved score in a file
     * @param score is value of score - Integer
     */
    public static void saveScore(int score) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            if(loadScore(0) < score) {
                oos.writeInt(score);
            }
            System.out.println("Score saved");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method for get a score from serial-file
     * @param defaultValue - the value that will be returned if the file is missing
     * @return value of score - Integer
     */
    public static int loadScore(int defaultValue) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return ois.readInt();
        } catch (IOException e) {
            System.out.println("Нет сохранений: " + defaultValue);
            return defaultValue;
        }
    }
}
