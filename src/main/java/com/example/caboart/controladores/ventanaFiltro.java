package com.example.caboart.controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class ventanaFiltro {
    private Stage stageAnterior;

    public void setStageAnterior(Stage stageAnterior) {
        this.stageAnterior = stageAnterior;
    }
    private void cerrarVentana() {
        Stage stage = (Stage) volver.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana2() {
        Stage stage = (Stage) inicio.getScene().getWindow();
        stage.close();
    }
    private void cerrarVentana3() {
        Stage stage = (Stage) ventaDeObra.getScene().getWindow();
        stage.close();
    }
    @FXML
    private Button Artistas;

    @FXML
    private Button inicio;

    @FXML
    private Button ventaDeObra;

    @FXML
    private Button volver;

    @FXML
    private Button escultura;


    @FXML
    void VerArtistas(ActionEvent event) {

    }

    @FXML
    void VerObras(ActionEvent event) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/caboart/views/arteVisual.fxml"));
            Parent root = loader.load();
            cerrarVentana3();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void VerVolver(ActionEvent event) {

        Stage stageActual = (Stage) volver.getScene().getWindow();
        stageActual.close();


        if (stageAnterior != null) {
            stageAnterior.show();
        } else {

            System.err.println("Stage anterior no disponible. Volviendo al inicio por defecto.");
            Verinicio(event);
        }
    }

    @FXML
    void Verinicio(ActionEvent event) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/caboart/views/hello-view.fxml"));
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
    void Verescultura(ActionEvent event) {

    }


}
