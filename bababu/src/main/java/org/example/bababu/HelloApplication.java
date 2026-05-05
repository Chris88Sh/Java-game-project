package org.example.bababu;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;

import java.util.Random;

public class HelloApplication extends Application {

    private int number;
    private int attempts;

    @Override
    public void start(Stage primaryStage) {

        Label label1, label2, messageLabel;
        TextField textField;
        Button btnOk, btnNewGame;
        VBox vbox;
        Scene scene;

        label1 = new Label("Input number (1-10):");
        textField = new TextField();
        label2 = new Label("You have 3 attempts to guess a number");
        messageLabel = new Label();

        textField.setMaxWidth(250);

        btnNewGame = new Button("New Game");
        btnNewGame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                newGame(textField, messageLabel);
            }
        });

        btnOk = new Button("OK");
        btnOk.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                checkGuess(textField, messageLabel);
            }
        });

        vbox = new VBox(label1, textField, label2, btnOk, btnNewGame, messageLabel);
        vbox.setSpacing(20);
        vbox.setAlignment(Pos.CENTER);

        scene = new Scene(vbox, 300, 300);

        primaryStage.setTitle("Guess a number");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void newGame(TextField textField, Label messageLabel) {
        Random r = new Random();
        number = r.nextInt(10) + 1;
        attempts = 0;
        textField.clear();
        messageLabel.setText("You have 3 attempts to guess a number.");
    }

    private void checkGuess(TextField textField, Label messageLabel) {
        try {
            int guess = Integer.parseInt(textField.getText());

            if (guess < 1 || guess > 10) {
                messageLabel.setText("Error: enter a number between 1 and 10");
                return;
            }

            attempts++;

            if (guess == number) {
                messageLabel.setText("You win ^-^!");
            } else if (attempts >= 3) {
                messageLabel.setText("Sorry, but you used all of your 3 attempts. You Lost :<");
            } else if (guess < number) {
                messageLabel.setText("My number is greater than yours");
            } else {
                messageLabel.setText("My number is less than yours");
            }

        } catch (NumberFormatException e) {
            messageLabel.setText("Error: Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
