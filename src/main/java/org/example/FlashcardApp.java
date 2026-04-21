package org.example;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.*;
import java.util.*;
public class FlashcardApp extends Application {
    ArrayList<String[]> cards = new ArrayList<>();
    int index = 0;
    boolean showingAnswer = false;
    @Override
    public void start(Stage stage) {
        Label indexLabel = new Label();
        Label cardLabel = new Label();
        cardLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        cardLabel.setWrapText(true);
        cardLabel.setAlignment(Pos.CENTER);
        loadCards();
        if (cards.isEmpty()) {
            cardLabel.setText("No cards found.");
        } else {
            updateCard(indexLabel, cardLabel);
        }
        Button flipBtn = new Button("Flip");
        Button nextBtn = new Button("Next");
        Button prevBtn = new Button("Previous");
        flipBtn.setOnAction(e -> {
            showingAnswer = !showingAnswer;
            updateCard(indexLabel, cardLabel);
        });
        nextBtn.setOnAction(e -> {
            index = (index + 1) % cards.size();
            showingAnswer = false;
            updateCard(indexLabel, cardLabel);
        });
        prevBtn.setOnAction(e -> {
            index = (index - 1 + cards.size()) % cards.size();
            showingAnswer = false;
            updateCard(indexLabel, cardLabel);
        });
        VBox root = new VBox(16, indexLabel, cardLabel, flipBtn, nextBtn, prevBtn);
        root.setAlignment(Pos.CENTER);
        stage.setScene(new Scene(root, 480, 300));
        stage.show();
    }
    void loadCards() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("cards.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                cards.add(line.split("\\|"));
            }
            br.close();
        } catch (Exception e) {}
    }
    void updateCard(Label indexLabel, Label cardLabel) {
        if (cards.isEmpty()) return;
        String[] card = cards.get(index);
        indexLabel.setText("Card " + (index + 1) + " / " + cards.size());
        if (showingAnswer) {
            cardLabel.setText(card[1]);
            cardLabel.setStyle("-fx-background-color: lightgreen; -fx-font-size: 20;");
        } else {
            cardLabel.setText(card[0]);
            cardLabel.setStyle("-fx-background-color: lightblue; -fx-font-size: 20;");
        }
    }
    public static void main(String[] args) {
        launch();
    }
}