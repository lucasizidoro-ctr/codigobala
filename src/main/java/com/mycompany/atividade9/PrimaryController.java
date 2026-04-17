package com.mycompany.atividade9;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class PrimaryController {

   
    @FXML
private Button btnRecomecar;
    
    @FXML
    private void abrirRua() throws IOException {

        Stage novoStage = new Stage();
        novoStage.setTitle("Rua Abandonada");

        Parent root =
            FXMLLoader.load(getClass().getResource("rua.fxml"));

        novoStage.setScene(new Scene(root, 640, 480));
        novoStage.show();
    
    }

    // RADIO
    @FXML
    private void abrirRadio() throws IOException {

        Stage novoStage = new Stage();
        novoStage.setTitle("Rádio");

        Parent root =
            FXMLLoader.load(getClass().getResource("radio.fxml"));

        novoStage.setScene(new Scene(root, 640, 480));
        novoStage.show();
    }
@FXML
private void abrirMercado() throws IOException {

    Stage novoStage = new Stage();
    novoStage.setTitle("Mercado");

    Parent root =
        FXMLLoader.load(getClass().getResource("mercado.fxml"));

    novoStage.setScene(new Scene(root, 640, 480));
    novoStage.show();
}
@FXML
private void abrirZumbi() throws IOException {

    Stage novoStage = new Stage();
    novoStage.setTitle("Perigo!");

    Parent root =
        FXMLLoader.load(getClass().getResource("zumbi.fxml"));

   novoStage.setScene(new Scene(root, 640, 480));
    novoStage.show();
}

@FXML
private void abrirFinal() throws IOException {

    Stage novoStage = new Stage();
    novoStage.setTitle("Fim");

    Parent root =
        FXMLLoader.load(getClass().getResource("final.fxml"));

   novoStage.setScene(new Scene(root, 640, 480));
    novoStage.show();
}

    @FXML
    private void fechar(ActionEvent event) {

        Stage stage =
            (Stage)((Node)event.getSource())
            .getScene()
            .getWindow();

        stage.close();
    }
@FXML
private void recomecar() throws IOException {

    Stage novoStage = new Stage();
    novoStage.setTitle("Abrigo");

    Parent root =
        FXMLLoader.load(getClass().getResource("primary.fxml"));

   novoStage.setScene(new Scene(root, 640, 480));
    novoStage.show();

    // fecha janela atual
    Stage stageAtual =
        (Stage) btnRecomecar.getScene().getWindow();

    stageAtual.close();
}

@FXML
private Button btnVoltarRua;

@FXML
private void voltarRua() throws IOException {

    Stage novoStage = new Stage();
    novoStage.setTitle("Rua");

    Parent root =
        FXMLLoader.load(getClass().getResource("rua.fxml"));

    novoStage.setScene(new Scene(root, 640, 480));
    novoStage.show();

    Stage stageAtual =
        (Stage) btnVoltarRua.getScene().getWindow();

    stageAtual.close();
}

@FXML
private Button btnCorrer;

@FXML
private void correr() throws IOException {

    Stage novoStage = new Stage();
    novoStage.setTitle("Rua");

    Parent root =
        FXMLLoader.load(getClass().getResource("rua.fxml"));

  novoStage.setScene(new Scene(root, 640, 480));
    novoStage.show();

    Stage stageAtual =
        (Stage) btnCorrer.getScene().getWindow();

    stageAtual.close();
}
@FXML
private Button btnAbrigo;

@FXML
private void voltarAbrigo() throws IOException {

    Stage novoStage = new Stage();
    novoStage.setTitle("Rua");

    Parent root =
        FXMLLoader.load(getClass().getResource("primary.fxml"));

  novoStage.setScene(new Scene(root, 640, 480));
    novoStage.show();

    Stage stageAtual =
        (Stage) btnAbrigo.getScene().getWindow();

    stageAtual.close();
}
}
