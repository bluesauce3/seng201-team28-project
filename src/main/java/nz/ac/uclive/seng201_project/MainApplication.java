package nz.ac.uclive.seng201_project;

import javafx.application.Application;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Opens game in mainContainer into new Stage, with title
 */
public class MainApplication extends Application {
    /**
     * Title shown at top of minimized window
     */
    private final String TITLE = "Title";
    /**
     * Runs at the launch of the game; intializes stage in fullscreen, sets title to TITLE,
     * and opens main container
     * @param stage Stage the game opens in
     * @throws IOException
     */
    @Override
    public void start(Stage stage) throws IOException {
        GameManager.initialiseAdventurerTypes();
        SceneManager.stage = stage;
        stage.setTitle(TITLE);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.setMinWidth(640 + 32);
        stage.setMinHeight(360);
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("main.fxml"))));
        stage.show();
    }


}
