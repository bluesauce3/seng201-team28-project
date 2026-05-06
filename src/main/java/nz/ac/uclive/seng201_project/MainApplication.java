package nz.ac.uclive.seng201_project;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

/**
 * Opens game in mainContainer into new Stage, with title
 */
public class MainApplication extends Application {
    /**
     * Title shown at top of minimized window
     */
    private final String TITLE = "Amazon Adventure Guild Game Thats Cool in the Year 2024 in the Ocean with Fish and Stuff and also a really long title to test the window resizing and stuff like that";
    /**
     * Runs at the launch of the game; intializes stage in fullscreen, sets title to TITLE,
     * and opens main container
     * @param stage Stage the game opens in
     * @throws IOException
     */
    @Override
    public void start(Stage stage) throws IOException {
        GameManager.initialise();
        SceneManager.stage = stage;
        stage.setTitle(TITLE);
        stage.setFullScreen(true);
        stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        stage.setFullScreenExitHint("");
        stage.setMinWidth(640);
        stage.setMinHeight(360 + 32);
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("main.fxml"))));
        stage.show();
    }


}
