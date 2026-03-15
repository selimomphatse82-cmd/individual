module com.example.resturant {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.resturant to javafx.fxml;
    exports com.example.resturant;
}