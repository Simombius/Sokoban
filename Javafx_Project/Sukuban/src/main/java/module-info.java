module com.example.sukuban {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sukuban to javafx.fxml;
    exports com.example.sukuban;
}