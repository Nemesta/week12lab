package org.example;
import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
public class CountdownTimer extends Application {
    int remainingSeconds = 0;
    Timeline timeline;
    @Override
    public void start(Stage stage) {
        TextField input = new TextField();
        Label timeLabel = new Label("00:00");
        timeLabel.setStyle("-fx-font-size: 52px; -fx-font-weight: bold;");
        Button startBtn = new Button("Start");
        Button pauseBtn = new Button("Pause/Resume");
        Button resetBtn = new Button("Reset");
        startBtn.setOnAction(e -> {
            try {
                int minutes = Integer.parseInt(input.getText().trim());
                remainingSeconds = minutes * 60;

                timeline = new Timeline(new KeyFrame(Duration.seconds(1), ev -> {
                    remainingSeconds--;
                    int min = remainingSeconds / 60;
                    int sec = remainingSeconds % 60;
                    timeLabel.setText(String.format("%02d:%02d", min, sec));

                    if (remainingSeconds <= 0) {
                        timeline.stop();
                        FadeTransition ft = new FadeTransition(Duration.seconds(0.5), timeLabel);
                        ft.setFromValue(1.0);
                        ft.setToValue(0.1);
                        ft.setAutoReverse(true);
                        ft.setCycleCount(Animation.INDEFINITE);
                        ft.play();

                        timeLabel.setStyle("-fx-text-fill: red; -fx-font-size: 52px;");
                    }
                }));
                timeline.setCycleCount(Animation.INDEFINITE);
                timeline.play();
            } catch (Exception ex) {
                timeLabel.setText("Invalid input");
            }
        });
        pauseBtn.setOnAction(e -> {
            if (timeline != null) {
                if (timeline.getStatus() == Animation.Status.RUNNING) {
                    timeline.pause();
                } else {
                    timeline.play();
                }
            }
        });
        resetBtn.setOnAction(e -> {
            if (timeline != null) timeline.stop();
            remainingSeconds = 0;
            timeLabel.setText("00:00");
        });
        VBox root = new VBox(16, input, timeLabel, startBtn, pauseBtn, resetBtn);
        root.setAlignment(Pos.CENTER);
        stage.setScene(new Scene(root, 340, 260));
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}