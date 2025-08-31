package com.kshitij.TIC_TAC_TOE.Service;

import com.kshitij.TIC_TAC_TOE.Model.Game;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class GameService {

    private static Game game;

    public Game startNewGame(boolean vsComputer) {
        game = new Game(vsComputer);
        return game;
    }

    public Game makeMove(int row, int col) {
        validateGameInProgress();
        validateMove(row, col);

        // Player move
        game.getBoard()[row][col] = game.getCurrentplayer();

        // Check winner/draw
        if (checkAndUpdateGameStatus(game.getCurrentplayer())) return game;

        // Switch turn
        switchTurn();

        // If computer's turn
        if (game.isVsComputer() && game.getCurrentplayer() == 'O') {
            makeComputerMove();
        }

        return game;
    }

    private void makeComputerMove() {
        Random rand = new Random();
        int row, col;
        do {
            row = rand.nextInt(3);
            col = rand.nextInt(3);
        } while (game.getBoard()[row][col] != ' ');

        game.getBoard()[row][col] = 'O';

        // Check winner/draw
        if (checkAndUpdateGameStatus('O')) return;

        // Switch turn back to human
        switchTurn();
    }

    //  Centralized game status check
    private boolean checkAndUpdateGameStatus(char player) {
        if (checkWinner(player)) {
            game.setStatus(player + "_WON");
            return true;
        }
        if (isDraw()) {
            game.setStatus("DRAW");
            return true;
        }
        return false;
    }

    //  Utility methods
    private void validateGameInProgress() {
        if (game == null) {
            throw new IllegalStateException("No game in progress. Start a new game first!");
        }
        if (!game.getStatus().equals("ONGOING")) {
            throw new IllegalStateException("Game is already over! Status: " + game.getStatus());
        }
    }

    private void validateMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            throw new IllegalArgumentException("Invalid cell position!");
        }
        if (game.getBoard()[row][col] != ' ') {
            throw new IllegalArgumentException("Cell already occupied!");
        }
    }

    private void switchTurn() {
        game.setCurrentplayer(game.getCurrentplayer() == 'X' ? 'O' : 'X');
    }

    private boolean checkWinner(char player) {
        char[][] b = game.getBoard();

        for (int i = 0; i < 3; i++) {
            if ((b[i][0] == player && b[i][1] == player && b[i][2] == player) ||
                    (b[0][i] == player && b[1][i] == player && b[2][i] == player)) {
                return true;
            }
        }

        return (b[0][0] == player && b[1][1] == player && b[2][2] == player) ||
                (b[0][2] == player && b[1][1] == player && b[2][0] == player);
    }

    private boolean isDraw() {
        for (char[] row : game.getBoard()) {
            for (char cell : row) {
                if (cell == ' ') return false;
            }
        }
        return true;
    }

    public Game getCurrentGame() {
        validateGameInProgress();
        return game;
    }

    public void resetGame() {
        game = null;
    }
}
