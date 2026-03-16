package com.example.imc;

import com.example.imc.model.Pessoa;
import com.example.imc.utils.ArquivoUtil;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class IMCApp extends Application {
    private TableView<Pessoa> tabela = new TableView<>();
    private ObservableList<Pessoa> dados = FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {
        // Campos de entrada
        TextField txtNome = new TextField();
        txtNome.setPromptText("Nome");
        TextField txtAltura = new TextField();
        txtAltura.setPromptText("Altura (ex: 1.75)");
        TextField txtPeso = new TextField();
        txtPeso.setPromptText("Peso (ex: 70)");
        Label lblResultado = new Label("IMC: -");

        // Configuração da Tabela
        TableColumn<Pessoa, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        TableColumn<Pessoa, Double> colImc = new TableColumn<>("IMC");
        colImc.setCellValueFactory(new PropertyValueFactory<>("imc"));

        TableColumn<Pessoa, String> colClass = new TableColumn<>("Classificação");
        colClass.setCellValueFactory(new PropertyValueFactory<>("classificacao"));

        tabela.getColumns().addAll(colNome, colImc, colClass);
        tabela.setItems(dados);

        // Botões e Ações
        Button btnCalcular = new Button("Calcular e Adicionar");
        btnCalcular.setOnAction(e -> {
            try {
                String nome = txtNome.getText();
                double altura = Double.parseDouble(txtAltura.getText().replace(",", "."));
                double peso = Double.parseDouble(txtPeso.getText().replace(",", "."));

                Pessoa p = new Pessoa(nome, altura, peso);
                dados.add(p);
                lblResultado.setText(String.format("IMC: %.2f (%s)", p.getImc(), p.getClassificacao()));
            } catch (NumberFormatException ex) {
                lblResultado.setText("Erro: Use números válidos!");
            }
        });

        Button btnSalvar = new Button("Salvar no Arquivo");
        btnSalvar.setOnAction(e -> {
            try {
                ArquivoUtil.salvarPessoas(dados);
                new Alert(Alert.AlertType.INFORMATION, "Dados salvos com sucesso!").show();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, "Erro ao salvar: " + ex.getMessage()).show();
            }
        });

        Button btnCarregar = new Button("Carregar do Arquivo");
        btnCarregar.setOnAction(e -> {
            try {
                dados.setAll(ArquivoUtil.carregarPessoas());
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, "Erro ao carregar!").show();
            }
        });

        // Layout
        VBox form = new VBox(10, new Label("Cadastro"), txtNome, txtAltura, txtPeso, btnCalcular, lblResultado);
        HBox botoesArquivo = new HBox(10, btnSalvar, btnCarregar);
        VBox layoutPrincipal = new VBox(20, form, tabela, botoesArquivo);
        layoutPrincipal.setPadding(new Insets(15));

        primaryStage.setScene(new Scene(layoutPrincipal, 400, 550));
        primaryStage.setTitle("Calculadora de IMC Profissional");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
