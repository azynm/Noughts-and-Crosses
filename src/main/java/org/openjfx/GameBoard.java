 package org.openjfx;

public class GameBoard {
    int size;
    String[][] board;
    String currentPlayer = "X";

    public GameBoard(int size) {
        this.size = size;
        board = new String[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = "";
            }
        }

    }


    public void resetBoard(){
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = "";
            }
        }
        currentPlayer = "X";
    }

    public void switchPlayer(String player){
        switch (player){
            case "X":
                currentPlayer = "O";
                break;
            case "O":
                currentPlayer = "X";
                break;
        }
    }

    public String makeMove(int row, int col){
        if (board[row][col].isEmpty()){
            board[row][col] = currentPlayer;
            return currentPlayer;
        }
        return "";
    }

    public String checkWinner() {


        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= size - 3; j++) {
                if (!board[i][j].isEmpty() &&
                        board[i][j].equals(board[i][j + 1]) && board[i][j + 1].equals(board[i][j + 2])) {
                    return board[i][j];
                }
            }
        }

        for (int i = 0; i <= size - 3; i++) {
            for (int j = 0; j < size; j++) {
                if (!board[i][j].isEmpty() &&
                        board[i][j].equals(board[i + 1][j]) && board[i + 1][j].equals(board[i + 2][j])) {
                    return board[i][j];
                }
            }
        }

        for (int i = 0; i <= size - 3; i++) {
            for (int j = 0; j <= size - 3; j++) {
                if (!board[i][j].isEmpty() &&
                        board[i][j].equals(board[i + 1][j + 1]) && board[i + 1][j + 1].equals(board[i + 2][j + 2])) {
                    return board[i][j];
                }
            }
        }
        for (int i = 0; i <= size - 3; i++) {
            for (int j = 2; j < size; j++) {
                if (!board[i][j].isEmpty() &&
                        board[i][j].equals(board[i + 1][j - 1]) && board[i + 1][j - 1].equals(board[i + 2][j - 2])) {
                    return board[i][j];
                }
            }
        }



    

        boolean full = true;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j].isEmpty()) {
                    full = false;
                    break;
                }
            }
        }

        if (full) {
            return "d";
        }

        return "";
    }



}

