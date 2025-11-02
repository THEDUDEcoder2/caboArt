package com.example.caboart.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class cuenta {
    private void cerrarVentana() {
        Stage stage = (Stage) carrito.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana2() {
        Stage stage = (Stage) filtros.getScene().getWindow();
        stage.close();
    }

    @FXML
    private Button carrito;

    @FXML
    private Button filtros;

    @FXML
    private Button perfil;

    @FXML
    private Button recuperarContraseña;

    @FXML
    void VerCarrito(ActionEvent event) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/caboart/views/carrito.fxml"));
            Parent root = loader.load();
            cerrarVentana();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void VerFiltros(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/caboart/views/ventanaFiltro.fxml"));
            Parent root = loader.load();


            ventanaFiltro controllerFiltro = loader.getController();
            Stage stageActual = (Stage) ((Node)event.getSource()).getScene().getWindow();
            controllerFiltro.setStageAnterior(stageActual);


            stageActual.close();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void VerRecuperar(ActionEvent event) {

    }

    @FXML
    void Verperfil(ActionEvent event) {

    }

}