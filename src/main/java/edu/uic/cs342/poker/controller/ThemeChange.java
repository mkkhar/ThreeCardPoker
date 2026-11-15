package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.Main;
import javafx.scene.Scene;

public class ThemeChange {

    // true when the light theme is on, it stays the same while the app is open
    private static boolean lightTheme = false;

    // call this on every new scene so the chosen theme carries over to it
    public static void apply(Scene scene) {
        String light = Main.class.getResource("/edu/uic/cs342/poker/css/light.css").toExternalForm();
        scene.getStylesheets().remove(light);
        if (lightTheme) {
            scene.getStylesheets().add(light);
        }
    }

    // called by the theme button, flips the theme on the screen you are looking at
    public static void toggle(Scene scene) {
        lightTheme = !lightTheme;
        apply(scene);
    }
}