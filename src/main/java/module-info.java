module com.cartesting.cakegame {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;


    opens com.cartesting.cakegame to javafx.fxml;
    exports com.cartesting.cakegame;
}