package org.example;
import javafx.application.Application;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;
public class ContactBook extends Application {
    Stage stage;
    ListView<String> listView = new ListView<>();
    @Override
    public void start(Stage stage) {
        this.stage = stage;
        showScene1();
    }
    void showScene1() {
        loadContacts();
        Button addBtn = new Button("Add New");
        Button deleteBtn = new Button("Delete Selected");
        Button refreshBtn = new Button("Refresh");
        addBtn.setOnAction(e -> showScene2());
        deleteBtn.setOnAction(e -> {
            String selected = listView.getSelectionModel().getSelectedItem();
            if (selected == null) return;
            try {
                BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    if (!format(line).equals(selected)) {
                        sb.append(line).append("\n");
                    }
                }
                br.close();
                BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt"));
                bw.write(sb.toString());
                bw.close();
                loadContacts();
            } catch (Exception ex) {}
        });
        refreshBtn.setOnAction(e -> loadContacts());
        VBox root = new VBox(10, listView, addBtn, deleteBtn, refreshBtn);
        root.setPadding(new Insets(20));
        stage.setScene(new Scene(root, 480, 380));
        stage.show();
    }
    void showScene2() {
        TextField name = new TextField();
        TextField phone = new TextField();
        TextField email = new TextField();
        Label status = new Label();
        Button save = new Button("Save");
        Button cancel = new Button("Cancel");
        save.setOnAction(e -> {
            if (name.getText().isEmpty() || phone.getText().isEmpty() || email.getText().isEmpty()) {
                status.setText("Fill all fields!");
                return;
            }
            try {
                BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt", true));
                bw.write(name.getText() + "|" + phone.getText() + "|" + email.getText());
                bw.newLine();
                bw.close();
                showScene1();
            } catch (Exception ex) {
                status.setText("Error saving");
            }
        });
        cancel.setOnAction(e -> showScene1());
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Name"), 0, 0);
        grid.add(name, 1, 0);
        grid.add(new Label("Phone"), 0, 1);
        grid.add(phone, 1, 1);
        grid.add(new Label("Email"), 0, 2);
        grid.add(email, 1, 2);
        VBox root = new VBox(10, grid, save, cancel, status);
        root.setPadding(new Insets(20));
        stage.setScene(new Scene(root, 480, 380));
    }
    void loadContacts() {
        listView.getItems().clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                listView.getItems().add(format(line));
            }
            br.close();
        } catch (Exception e) {}
    }
    String format(String line) {
        String[] p = line.split("\\|");
        return p[0] + " --- " + p[1] + "@" + p[2];
    }
    public static void main(String[] args) {
        launch();
    }
}