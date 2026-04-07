module nz.ac.uclive.seng201_project {
    requires javafx.controls;
    requires javafx.fxml;


    opens nz.ac.uclive.seng201_project to javafx.fxml;
    exports nz.ac.uclive.seng201_project;
}