package br.edu;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class CadastroPessoaApp extends Application {

    private final List<Pessoa> listaPessoas = new ArrayList<>();
    private final ObservableList<Pessoa> dadosTabela = FXCollections.observableArrayList();

    private TextField campoNome;
    private TextField campoCpf;
    private TextField campoEmail;
    private TextField campoTelefone;
    private TableView<Pessoa> tableView;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Trabalho 2 - Cadastro de Pessoas");

        campoNome = criarCampo("Digite o nome");
        campoCpf = criarCampo("Digite o CPF");
        campoEmail = criarCampo("Digite o e-mail");
        campoTelefone = criarCampo("Digite o telefone");

        Button btnSalvar = new Button("Salvar");
        Button btnCancelar = new Button("Cancelar");
        Button btnListar = new Button("Listar");

        btnSalvar.setOnAction(evento -> salvarPessoa());
        btnCancelar.setOnAction(evento -> limparCampos());
        btnListar.setOnAction(evento -> listarPessoas());

        tableView = criarTabela();

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(8);
        formGrid.setAlignment(Pos.CENTER);
        formGrid.add(new Label("Nome:"), 0, 0);
        formGrid.add(campoNome, 1, 0);
        formGrid.add(new Label("CPF:"), 0, 1);
        formGrid.add(campoCpf, 1, 1);
        formGrid.add(new Label("E-mail:"), 0, 2);
        formGrid.add(campoEmail, 1, 2);
        formGrid.add(new Label("Telefone:"), 0, 3);
        formGrid.add(campoTelefone, 1, 3);

        HBox botoes = new HBox(10, btnSalvar, btnCancelar, btnListar);
        botoes.setAlignment(Pos.CENTER);

        VBox root = new VBox(15, formGrid, botoes, tableView);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 650, 430);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private TextField criarCampo(String prompt) {
        TextField campo = new TextField();
        campo.setPromptText(prompt);
        campo.setPrefWidth(300);
        return campo;
    }

    private TableView<Pessoa> criarTabela() {
        TableView<Pessoa> tabela = new TableView<>();

        TableColumn<Pessoa, String> colunaNome = criarColuna("Nome", "nome", 150);
        TableColumn<Pessoa, String> colunaCpf = criarColuna("CPF", "cpf", 120);
        TableColumn<Pessoa, String> colunaEmail = criarColuna("E-mail", "email", 200);
        TableColumn<Pessoa, String> colunaTelefone = criarColuna("Telefone", "telefone", 120);

        tabela.getColumns().addAll(colunaNome, colunaCpf, colunaEmail, colunaTelefone);
        tabela.setItems(dadosTabela);
        tabela.setPrefHeight(220);
        tabela.setPlaceholder(new Label("Nenhuma pessoa cadastrada."));

        return tabela;
    }

    private TableColumn<Pessoa, String> criarColuna(String titulo, String propriedade, int largura) {
        TableColumn<Pessoa, String> coluna = new TableColumn<>(titulo);
        coluna.setCellValueFactory(new PropertyValueFactory<>(propriedade));
        coluna.setPrefWidth(largura);
        return coluna;
    }

    private void salvarPessoa() {
        String nome = campoNome.getText().trim();
        String cpf = campoCpf.getText().trim();
        String email = campoEmail.getText().trim();
        String telefone = campoTelefone.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty() || telefone.isEmpty()) {
            mostrarAlerta("Atencao", "Preencha todos os campos antes de salvar.");
            return;
        }

        Pessoa pessoa = new Pessoa(nome, cpf, email, telefone);
        listaPessoas.add(pessoa);
        dadosTabela.add(pessoa);

        System.out.println("Pessoa salva: " + pessoa);
        limparCampos();
    }

    private void limparCampos() {
        campoNome.clear();
        campoCpf.clear();
        campoEmail.clear();
        campoTelefone.clear();
        campoNome.requestFocus();
    }

    private void listarPessoas() {
        System.out.println();
        System.out.println("LISTA DE PESSOAS CADASTRADAS");

        if (listaPessoas.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        } else {
            for (int i = 0; i < listaPessoas.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, listaPessoas.get(i));
            }
        }

        System.out.println("------------------------------");
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public static class Pessoa {
        private final String nome;
        private final String cpf;
        private final String email;
        private final String telefone;

        public Pessoa(String nome, String cpf, String email, String telefone) {
            this.nome = nome;
            this.cpf = cpf;
            this.email = email;
            this.telefone = telefone;
        }

        public String getNome() {
            return nome;
        }

        public String getCpf() {
            return cpf;
        }

        public String getEmail() {
            return email;
        }

        public String getTelefone() {
            return telefone;
        }

        @Override
        public String toString() {
            return String.format("Nome: %s | CPF: %s | E-mail: %s | Telefone: %s",
                    nome, cpf, email, telefone);
        }
    }
}
