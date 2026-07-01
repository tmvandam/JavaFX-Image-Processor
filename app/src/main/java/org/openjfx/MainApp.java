package org.openjfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("main-view.fxml"));
        
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        
        SplitPane splitPane = new SplitPane();

        StackPane leftLayout = new StackPane(new Label("Left Section"));
        StackPane rightLayout = new StackPane(new Label("Right Section"));

        splitPane.getItems().addAll(leftLayout, rightLayout);

        Scene splitScene = new Scene(splitPane, 600, 400);

        Image appIcon16 = new Image(getClass().getResourceAsStream("images/icon16.png"));
        Image appIcon32 = new Image(getClass().getResourceAsStream("images/icon32.png"));
        Image appIcon48 = new Image(getClass().getResourceAsStream("images/icon48.png"));
        Image appIcon256 = new Image(getClass().getResourceAsStream("images/icon256.png"));
        Image appIcon512 = new Image(getClass().getResourceAsStream("images/icon512.png"));
        Image appIcon1024 = new Image(getClass().getResourceAsStream("images/icon1024.png"));
        stage.getIcons().addAll(appIcon16, appIcon32, appIcon48, appIcon256, appIcon512, appIcon1024);

        stage.setTitle("Image Processor (JavaFX and Gradle)");
        stage.setScene(scene);
        //stage.setScene(splitScene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}