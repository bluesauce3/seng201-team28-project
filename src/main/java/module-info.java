module nz.ac.uclive.seng201_project {
    requires transitive javafx.base;
    requires transitive javafx.graphics;
    requires transitive javafx.controls;
    requires transitive javafx.fxml;
    requires transitive javafx.media;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires java.naming;
    requires java.desktop;

    opens nz.ac.uclive.seng201_project to javafx.fxml;
    exports nz.ac.uclive.seng201_project;
    exports nz.ac.uclive.seng201_project.controllers;
    opens nz.ac.uclive.seng201_project.controllers to javafx.fxml, com.fasterxml.jackson.databind;
}