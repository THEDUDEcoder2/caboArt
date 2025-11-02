package com.example.caboart.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class pantallaInicio {
    private void cerrarVentana() {
        Stage stage = (Stage) carrito.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana2() {
        Stage stage = (Stage) perfil.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana3() {
        Stage stage = (Stage) filtros.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana4() {
        Stage stage = (Stage) arteGeneral.getScene().getWindow();
        stage.close();
    }
    @FXML
    private Button arteGeneral;

    @FXML
    private TextField buscarObras;

    @FXML
    private Button carrito;

    @FXML
    private Button escultura;

    @FXML
    private Button filtros;

    @FXML
    private Button perfil;

    @FXML
    void Verfiltros(ActionEvent event) {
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
    void verArtegeneral(ActionEvent event) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/caboart/views/arteVisual.fxml"));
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

    void verCarrito(ActionEvent event) {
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
    void verEscultura(ActionEvent event) {

    }

    @FXML
    void verPerfil(ActionEvent event) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/caboart/views/cuenta.fxml"));
            Parent root = loader.load();
            cerrarVentana2();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
