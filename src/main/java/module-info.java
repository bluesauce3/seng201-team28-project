module nz.ac.uclive.seng201_project {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires java.naming;

    opens nz.ac.uclive.seng201_project to javafx.fxml;
    exports nz.ac.uclive.seng201_project;
    exports nz.ac.uclive.seng201_project.controllers;
    opens nz.ac.uclive.seng201_project.controllers to javafx.fxml;
}