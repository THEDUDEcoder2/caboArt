package com.example.caboart.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class carrito {
    private void cerrarVentana() {
        Stage stage = (Stage) carrito.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana2() {
        Stage stage = (Stage) perfil.getScene().getWindow();
        stage.close();
    }
    @FXML
    private Button botonComprar;

    @FXML
    private Button carrito;

    @FXML
    private Button filtros;

    @FXML
    private Button perfil;

    @FXML
    private TableView<?> tablaDelCarrito;

    @FXML
    private TextField totalPrecio;

    @FXML
    private Button eliminar;

    @FXML
    void VerCarrito(ActionEvent event) {

    }

    @FXML
    void VerComprar(ActionEvent event) {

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
    void VerPerfil(ActionEvent event) {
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
    @FXML
    void eliminarCarrito(ActionEvent event) {

    }

}
