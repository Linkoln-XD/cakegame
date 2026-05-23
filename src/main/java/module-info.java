module com.cartesting.cakegame {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.cartesting.cakegame to javafx.fxml;
    exports com.cartesting.cakegame;
}