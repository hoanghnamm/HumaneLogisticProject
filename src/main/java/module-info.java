module project.app.humanelogistics {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;


    opens project.app.humanelogistics to javafx.fxml;
    exports project.app.humanelogistics;
    exports project.app.humanelogistics.controller;
    opens project.app.humanelogistics.controller to javafx.fxml;
}