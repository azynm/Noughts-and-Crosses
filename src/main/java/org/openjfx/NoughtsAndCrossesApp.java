package org.openjfx;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class NoughtsAndCrossesApp extends Application {

    GameBoard gameBoard;
    Button[][] buttonArr;

    Label label = new Label();
    GridPane grid = new GridPane();
    VBox root = new VBox();
    HBox forButtons = new HBox();
    Stage gameStage = new Stage();

    IntegerProperty xWins = new SimpleIntegerProperty(0);
    IntegerProperty oWins = new SimpleIntegerProperty(0);
    IntegerProperty draws = new SimpleIntegerProperty(0);


    String xName = "";
    String oName = "";

    Text xWinText = new Text();
    Text oWinText = new Text();
    Text drawsText = new Text();

    Text whoseGo = new Text();


    public void handleMove(Button button, int finalRow, int finalCol){
        String moveResult = gameBoard.makeMove(finalRow, finalCol);
        if ((moveResult.isEmpty())) {
            return;
        }
        button.setText(moveResult);
        String now;
        if (gameBoard.currentPlayer.equals("X")){
            now = xName;
        }
        else{
            now = oName;
        }

        switchGo(now);
        gameBoard.switchPlayer(gameBoard.currentPlayer);

        String winResult = gameBoard.checkWinner();
        if ((winResult.isEmpty())) {
            return;
        }

        switch (winResult){
            case "d":
                draws.set(draws.get() + 1);
                break;
            case "X":
                xWins.set(xWins.get() + 1);
                break;
            case "O":
                oWins.set(oWins.get() + 1);
                break;
        }

        if (!(winResult.isEmpty())) {
            root.setDisable(true);
            GameOver gameOver = new GameOver();
            String winnerName;
            if (winResult.equals("X")){
                winnerName = xName;
            }
            else if (winResult.equals("O")){
                winnerName = oName;
            }
            else{
                winnerName = "Nobody";
            }
            gameOver.gameOverScreen(winnerName, this);
        }



    }

    public void Leaderboard(){
        Stage leaderboardStage = new Stage();
        leaderboardStage.setMinHeight(500);
        leaderboardStage.setMinWidth(500);
        VBox leaderboardBox = new VBox();
        leaderboardBox.setAlignment(Pos.CENTER);
        leaderboardBox.setPadding(new Insets(30, 50, 30, 30));
        leaderboardBox.setSpacing(20);
        

        xWinText.textProperty().bind(Bindings.createStringBinding(() -> xName + "'s Wins: " + xWins.get(),
                xWins));
        oWinText.textProperty().bind(Bindings.createStringBinding(() -> oName + "'s Wins: " + oWins.get(),
                oWins));
        drawsText.textProperty().bind(Bindings.createStringBinding(() -> "Draws: " + draws.get(),
                draws));


        Button closeButton = new Button("Close");
        closeButton.setMinWidth(100);
        closeButton.setMinHeight(75);
        closeButton.setFont(new Font("Arial", 20));
        closeButton.setOnAction(event -> {leaderboardStage.close();});


        leaderboardBox.getChildren().addAll(xWinText, oWinText, drawsText, closeButton);
        
        Scene leaderboardScene = new Scene(leaderboardBox, 500, 500);
        leaderboardStage.setScene(leaderboardScene);
        leaderboardStage.setTitle("Leaderboard");
        leaderboardStage.show();


    }


    public void handleReset(){
        for (int i = 0; i < gameBoard.size; i++) {
            for (int j = 0; j < gameBoard.size; j++) {
                buttonArr[i][j].setText("");
            }
        }
        this.gameBoard.resetBoard();
        whoseGo.setText(xName+"'s turn");
    }

    public void switchGo(String who){
        if (who.equals(xName)) {
            whoseGo.setText(oName+"'s turn");
        }
        else if (who.equals(oName)) {
            whoseGo.setText(xName+"'s turn");
        }
    }

    public void startGame(Stage stage, String p1, String p2, int inputSize) {
        System.out.println("started");
        gameStage = stage;
        root = new VBox();
        forButtons = new HBox();
        forButtons.getChildren().clear();
        root.getChildren().clear();
        grid.getChildren().clear();

        gameBoard = new GameBoard(inputSize);
        buttonArr = new Button[gameBoard.size][gameBoard.size];
        grid.setAlignment(Pos.CENTER);
        int dimensions = gameBoard.size * 100;
        grid.setMinWidth(dimensions);
        grid.setMinHeight(dimensions);
        grid.setVgap(5);
        grid.setHgap(5);

        label.setFont(new Font("Arial", 20));
        grid.setPadding(new Insets(20, 0, 40, 0));


        for (int i = 0; i < gameBoard.size ; i++) {
            for (int j = 0; j < gameBoard.size; j++) {
                Button button = new Button();
                button.setText("");
                button.setMinWidth(Math.min(400 / gameBoard.size, 150));
                button.setMinHeight(Math.min(400 / gameBoard.size, 150));
                int finalI = i;
                int finalJ = j;
                button.setOnAction(event -> {handleMove(button, finalI, finalJ);});
                buttonArr[finalI][finalJ] = button;
                grid.add(button, j, i);
            }
        }

        root.setPadding(new Insets(20, 20, 0, 20));
        root.setAlignment(Pos.TOP_CENTER);

        forButtons.setAlignment(Pos.TOP_CENTER);
        forButtons.setSpacing(10);

        Scene scene = new Scene(root, 500, 600);
        gameStage.setScene(scene);

        xName = p1;
        oName = p2;
        xWins.set(0);
        oWins.set(0);
        draws.set(0);

        whoseGo.setFont(Font.font("Arial", 20));
        whoseGo.setText(xName+"s turn");


        xWinText.setFont(new Font("Arial", 20));
        oWinText.setFont(new Font("Arial", 20));
        drawsText.setFont(new Font("Arial", 20));


        Button resetButton = new Button("Reset");
        resetButton.setMinWidth(100);
        resetButton.setMinHeight(75);
        resetButton.setFont(new Font("Arial", 20));
        resetButton.setOnAction(event -> {handleReset();});


        Button leaderboardButton = new Button("Leaderboard");
        leaderboardButton.setMinWidth(100);
        leaderboardButton.setMinHeight(75);
        leaderboardButton.setFont(new Font("Arial", 20));
        leaderboardButton.setOnAction(event -> {Leaderboard();});


        forButtons.getChildren().addAll(resetButton, leaderboardButton);
        root.getChildren().addAll(forButtons, grid);
        root.getChildren().add(label);


        gameStage.setTitle("NoughtsAndCrosses");
        gameStage.show();



    }

    public class GameOver {

        public void gameOverScreen(String winner, NoughtsAndCrossesApp app){
            Stage endStage = new Stage();
            endStage.setMinHeight(500);
            endStage.setMinWidth(300);
            VBox endBox = new VBox();
            endBox.setAlignment(Pos.CENTER);
            endBox.setPadding(new Insets(30, 50, 30, 30));
    
            Label winMessage = new Label();
            winMessage.setText(winner + " wins!");
            winMessage.setFont(new Font("Arial", 20));
    
            Button mainMenu = new Button("Main Menu");
            mainMenu.setMinWidth(100);
            mainMenu.setMinHeight(75);
            mainMenu.setFont(new Font("Arial", 20));
            mainMenu.setOnAction(event -> {
                endStage.close();
                app.gameStage.close();
                app.start(new Stage());
            });
    
            Button rematch = new Button("Rematch");
            rematch.setMinWidth(100);
            rematch.setMinHeight(75);
            rematch.setFont(new Font("Arial", 20));
            rematch.setOnAction(event -> {
                endStage.close();
                app.gameBoard.resetBoard();
                app.handleReset();
                app.root.setDisable(false);
            });
    
            endBox.getChildren().addAll(winMessage, mainMenu, rematch);
            endBox.setSpacing(20);
    
    
    
            Scene endScene = new Scene(endBox, 300, 200);
            endStage.setScene(endScene);
            endStage.setTitle("Game Over");
            endStage.show();
    
    
        }
        
    }


    @Override
    public void start(Stage stage) {
        GridPane base = new GridPane();
        base.setAlignment(Pos.CENTER);
        base.setPadding(new Insets(30, 50, 30, 30));
        base.setVgap(20);
        base.setHgap(20);
        final TextField p1 = new TextField();
        p1.setPromptText("Player 1");
        p1.setPrefColumnCount(10);
        p1.getText();
        GridPane.setConstraints(p1, 0, 0);
        base.getChildren().add(p1);
        final TextField p2 = new TextField();
        p2.setPromptText("Player 2");
        GridPane.setConstraints(p2, 0, 1);
        base.getChildren().add(p2);



        Slider chooseSize = new Slider(2, 10, 3);
        chooseSize.setMajorTickUnit(1);
        chooseSize.setShowTickLabels(true);
        chooseSize.setShowTickMarks(true);
        chooseSize.setMajorTickUnit(1);
        chooseSize.setMinorTickCount(0);
        chooseSize.setSnapToTicks(true);
        GridPane.setConstraints(chooseSize, 1, 0);
        base.getChildren().add(chooseSize);

        Text selectedSize = new Text();
        base.setConstraints(selectedSize, 1, 1);

        selectedSize.textProperty().bind(Bindings.createStringBinding(() -> "Size is: " + (int) chooseSize.getValue(),
         chooseSize.valueProperty()));

        base.getChildren().add(selectedSize);





        Button play = new Button("Play");
        GridPane.setConstraints(play, 0, 2);
        base.getChildren().add(play);

        play.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if ((p1.getText() != null) && (!(p1.getText().isEmpty())) && (p2.getText() != null)
                        && (!(p2.getText().isEmpty())) ) {
                    String player1 = p1.getText().trim();
                    String player2 = p2.getText().trim();

                    System.out.println("here");
                    startGame(stage, player1, player2, (int) chooseSize.getValue());
                }
            }
        });



        stage.setScene(new Scene(base));
        stage.setTitle("Menu");
        stage.show();

    }



}
