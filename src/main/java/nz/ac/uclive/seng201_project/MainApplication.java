package nz.ac.uclive.seng201_project;

import javafx.application.Application;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


public class MainApplication extends Application {
    String TITLE = "Title";
    @Override
    public void start(Stage stage) throws IOException {
        SceneManager.stage = stage;
        stage.setTitle(TITLE);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        SceneManager.switchScene("title.fxml");
        stage.show();
    }

}
