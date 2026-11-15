package edu.uic.cs342.poker.controller;

import javafx.beans.binding.Bindings;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class ScreenFit {

    // every screen is laid out at this size, then scaled to the window
    private static final double DESIGN_WIDTH = 600;
    private static final double DESIGN_HEIGHT = 400;

    // makes the screen grow or shrink with the window and keep its proportions
    public static void fit(Scene scene) {
        Parent content = scene.getRoot();

        // give the screen a fixed size so it lays out the same way every time
        if (content instanceof Region) {
            Region region = (Region) content;
            region.setMinSize(DESIGN_WIDTH, DESIGN_HEIGHT);
            region.setPrefSize(DESIGN_WIDTH, DESIGN_HEIGHT);
            region.setMaxSize(DESIGN_WIDTH, DESIGN_HEIGHT);
        }

        // take the screen off the scene first so it can go inside the new container
        scene.setRoot(new Group());

        // a Group keeps the screen at its normal size, the scale below does the resizing
        Group holder = new Group(content);
        StackPane frame = new StackPane(holder);
        // same style class as the screen, so the empty space around it matches the theme
        frame.getStyleClass().addAll(content.getStyleClass());

        // scale by whichever is tighter, width or height, so nothing gets cut off
        content.scaleXProperty().bind(Bindings.min(
                frame.widthProperty().divide(DESIGN_WIDTH),
                frame.heightProperty().divide(DESIGN_HEIGHT)));
        content.scaleYProperty().bind(content.scaleXProperty());

        scene.setRoot(frame);
    }
}