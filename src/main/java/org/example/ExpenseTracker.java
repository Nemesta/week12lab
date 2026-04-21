package org.example;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;
public class ExpenseTracker extends Application {
    @Override
    public void start(Stage stage) {
        TextField categoryField = new TextField();
        TextField amountField = new TextField();
        TextField noteField = new TextField();
        Label status = new Label();
        TextArea summaryArea = new TextArea();
        summaryArea.setEditable(false);
        Button addBtn = new Button("Add Expense");
        Button showBtn = new Button("Show Summary");
        Button clearBtn = new Button("Clear Fields");
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));
        grid.add(new Label("Category:"), 0, 0);
        grid.add(categoryField, 1, 0);
        grid.add(new Label("Amount:"), 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(new Label("Note:"), 0, 2);
        grid.add(noteField, 1, 2);
        addBtn.setOnAction(e -> {
            String cat = categoryField.getText().trim();
            String amt = amountField.getText().trim();
            String note = noteField.getText().trim();
            if (cat.isEmpty() || amt.isEmpty()) {
                status.setText("Error: Fill required fields");
                status.setStyle("-fx-text-fill: red;");
                return;
            }
            try {
                double amount = Double.parseDouble(amt);
                BufferedWriter bw = new BufferedWriter(new FileWriter("expenses.txt", true));
                bw.write(cat + "|" + amount + "|" + note);
                bw.newLine();
                bw.close();
                status.setText("Saved!");
                status.setStyle("-fx-text-fill: green;");
            } catch (Exception ex) {
                status.setText("Invalid amount!");
                status.setStyle("-fx-text-fill: red;");
            }
        });
        showBtn.setOnAction(e -> {
            summaryArea.clear();
            double total = 0;
            try {
                BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
                String line;
                while ((line = br.readLine()) != null) {
                    String[] p = line.split("\\|");
                    String cat = p[0];
                    double amt = Double.parseDouble(p[1]);
                    String note = p.length > 2 ? p[2] : "";
                    total += amt;
                    summaryArea.appendText(cat + " --- $" + amt + " (" + note + ")\n");
                }
                br.close();
                summaryArea.appendText("\nTotal: $" + total);
            } catch (Exception ex) {
                summaryArea.setText("Error reading file.");
            }
        });
        clearBtn.setOnAction(e -> {
            categoryField.clear();
            amountField.clear();
            noteField.clear();
            status.setText("");
        });
        VBox root = new VBox(12, grid, addBtn, showBtn, clearBtn, status, summaryArea);
        root.setPadding(new Insets(20));
        stage.setTitle("Expense Tracker");
        stage.setScene(new Scene(root, 460, 420));
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}