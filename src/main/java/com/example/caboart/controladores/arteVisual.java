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

public class arteVisual {
    private void cerrarVentana() {
        Stage stage = (Stage) carrito.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana2() {
        Stage stage = (Stage) filtro.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana3() {
        Stage stage = (Stage) fotografias.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana4() {
        Stage stage = (Stage) perfil.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana5() {
        Stage stage = (Stage) pintura.getScene().getWindow();
        stage.close();
    }
    @FXML
    private Button carrito;

    @FXML
    private Button filtro;

    @FXML
    private Button fotografias;

    @FXML
    private Button perfil;

    @FXML
    private Button pintura;

    @FXML
    void Vercarrito(ActionEvent event) {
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
    void Verfiltro(ActionEvent event) {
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
    void Verfotografias(ActionEvent event) {

    }

    @FXML
    void Verperfil(ActionEvent event) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/caboart/views/cuenta.fxml"));
            Parent root = loader.load();
            cerrarVentana4();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void Verpintura(ActionEvent event) {

    }

}
