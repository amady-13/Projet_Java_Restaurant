module fr.amady.tp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens fr.amady.tp.controller to javafx.fxml;
    opens fr.amady.tp.model to javafx.base; // INDISPENSABLE pour le TableView

    exports fr.amady.tp;
}