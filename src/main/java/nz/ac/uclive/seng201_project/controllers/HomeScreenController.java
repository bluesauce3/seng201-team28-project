package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import nz.ac.uclive.seng201_project.GameManager;

public class HomeScreenController {
    @FXML
    public void initialize() {
        System.out.println(GameManager.viewGuild());
    }
}
