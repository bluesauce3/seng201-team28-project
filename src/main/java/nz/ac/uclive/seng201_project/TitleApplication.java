package nz.ac.uclive.seng201_project;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


public class TitleApplication extends Application {
    String TITLE = "Title";
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TitleApplication.class.getResource("title.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        stage.setTitle(TITLE);
        stage.setScene(scene);
        stage.show();
    }
}
