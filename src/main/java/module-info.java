module com.example.oi {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.oi to javafx.fxml;
    exports com.example.oi;
}