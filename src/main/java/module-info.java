module com.livraria {
    requires javafx.controls;
    requires javafx.fxml;

    opens br.com.livraria.view to javafx.fxml;
    exports br.com.livraria.view;
    exports br.com.livraria.controller;
    exports br.com.livraria.model;
}
