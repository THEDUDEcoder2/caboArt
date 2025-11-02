module com.example.caboart {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    exports com.example.caboart.utils;
    exports com.example.caboart.controladores;
    exports com.example.caboart;


    opens com.example.caboart to javafx.fxml;
    opens com.example.caboart.controladores to javafx.fxml;
    opens com.example.caboart.utils to javafx.fxml;
}
