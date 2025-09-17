module com.example.javafxalakzatok {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafxalakzatok to javafx.fxml;
    exports com.example.javafxalakzatok;
}