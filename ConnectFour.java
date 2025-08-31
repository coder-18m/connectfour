// This class represents a game of connect four and extends the AbstractStrategyGame class
import java.util.Scanner;

public class ConnectFour extends AbstractStrategyGame {
    public static final String PLAYER_1_TOKEN = "X";
    public static final String PLAYER_2_TOKEN = "O";
    public static final int PLAYER_1 = 1;
    public static final int PLAYER_2 = 2;
    public static final int TIE = 0;
    public static final int GAME_IS_OVER = -1;
    public static final int GAME_NOT_OVER = -1;

    // fields
    private String[][] board;
    private boolean isPlayer1Turn;

    // Behavoir: This is a constructor that initializes a game of connect four
    // Exceptions: none
    // Returns: none
    // Parameters: none
    public ConnectFour() {
        board = new String[][] 
        {
            {"_","_","_","_","_","_","_"},
            {"_","_","_","_","_","_","_"},
            {"_","_","_","_","_","_","_"},
            {"_","_","_","_","_","_","_"},
            {"_","_","_","_","_","_","_"},
            {"_","_","_","_","_","_","_"},
        };
        isPlayer1Turn = true;
    }

    // Behavoir: This method returns the current playing board
    // Exceptions: none
    // Returns: String[][] - a 2D array of the board
    // Parameters: none
    public String[][] getBoard() {
        // getter method of baord for testing
        return board;
    }

    // Behavoir: This method provides the instructions to play a game of connect four
    // Exceptions: none
    // Returns: String - the instructions to play the game
    // Parameters: none
    public String instructions() {
        String result = "";
        result += "Player 1 goes first. Declare if you'd like to remove a piece from the";
        result += "bottom row or play. Enter the column to either remove or play to.";
        result += "Spaces with \"_\" are empty. The game ends when one player marks";
        result += "four cells in a row, or when the board is full, in which the game ends in a tie.";
        return result;
    }

    // Behavoir: This method outputs the current playing board
    // Exceptions: none
    // Returns: String - the current playing board
    // Parameters: none
    public String toString() {
        String result = "";
        for (int i = 0; i < board.length; i++) {
            result += "|";
            for (int j = 0; j < board[0].length; j++) {
                result += " " + board[i][j] + " |";
            }
            result += "\n";
        }
        return result;
    }

    // Behavoir: This method checks if there is a winnner by checking the rows, checking 
    //           the columns, and checking if there is a tie
    // Exceptions: none
    // Returns: int - returns 1 if player 1 wins, returns 2 if player 2 wins, returns 0 if there was a tie
    // Parameters: none
    public int getWinner() {
        for (int i = 0; i < board.length; i++) {
            int rowWinner = getRowWinner(i);
            if (rowWinner != GAME_NOT_OVER) {
                return rowWinner;
            }
        }
        for (int i = 0; i < board[0].length; i++) {
            int colWinner = getColWinner(i);
            if (colWinner != GAME_NOT_OVER) {
                return colWinner;
            }
        }

         return checkTie();

    }

    // Behavoir: This method checks if there are 4 player tokens (of the same player) in a row along a row
    // Exceptions: none
    // Returns: int - returns -1 for game not over, returns 1 if player 1 wins, returns 2 if player 2 wins
    // Parameters: row - the row number to check
    private int getRowWinner(int row) {
        // go through the specified row and check if there's four in a row
        int seriesCounter = 0;
        for (int i = 0; i < board[row].length; i++) {
            if (i > 0) {
                if (board[row][i].equals(board[row][i - 1])) {
                    seriesCounter++;
                } else {
                    seriesCounter = 0;
                }
            }
            if (seriesCounter == 3) {
                return getPlayer(board[row][i]);
            }
        }
        return GAME_NOT_OVER;
    }

    // Behavoir: This method checks if there are 4 player tokens (of the same player) in a row along a column
    // Exceptions: none
    // Returns: int - returns -1 for game not over, returns 1 if player 1 wins, returns 2 if player 2 wins
    // Parameters: column - the column number to check
    private int getColWinner(int col) {
        // go through the specified col and check if there's four in a row
        int seriesCounter = 0;
        for (int i = 0; i < board.length; i++) {
            if (i > 0) {
                if (board[i][col].equals(board[i - 1][col])) {
                    seriesCounter++;
                } else {
                    seriesCounter = 0;
                }
            }
            if (seriesCounter == 3) {
                return getPlayer(board[i][col]);
            }
        }
        return GAME_NOT_OVER;

    }

    // Behavoir: This method checks if the game is over and which player turn it is to play
    // Exceptions: none
    // Returns: int - returns -1 for game over, returns 1 if player 1's turn, returns 2 if player 2's turn
    // Parameters: none
    public int getNextPlayer() {
        if (isGameOver() == true) {
            return GAME_IS_OVER;
        }
        if(isPlayer1Turn == true) {
            return PLAYER_1;
        } else {
            return PLAYER_2;
        }
    }

    // Behavoir: This method inquires if a player would like to play or remove one of
    //           their own pieces from the bottom row. The player then selects a column
    //           to either play or remove from
    // Exceptions: if input is null -> throws IllegalArgumentException
    //             if input is not p or r -> throws IllegalArgumentException
    // Returns: none
    // Parameters: input - user input from a scanner
    public void makeMove(Scanner input) {
        if (input == null) {
            throw new IllegalArgumentException();
        }
        String currToken;
        if (isPlayer1Turn) {
            currToken = PLAYER_1_TOKEN;
        } else {
            currToken = PLAYER_2_TOKEN;
        }

        // would you like to remove one of your own pieces or play?
        System.out.print("Would you like to remove (r) one of your pieces or play (p)? ");
        String response = input.nextLine();
        if (response.equals("r")) {
            // able to remove any piece from the bottom row
            System.out.print("Which column would you like to remove from? ");
            int column = Integer.parseInt(input.nextLine());
            removePiece(column, currToken);
            isPlayer1Turn = !isPlayer1Turn;
        } else if (response.equals("p"))  {
            System.out.print("What column? ");
            int column = Integer.parseInt(input.nextLine());
            makeMove(column, currToken);
            isPlayer1Turn = !isPlayer1Turn;
        } else {
            throw new IllegalArgumentException("Invalid input, dawg");
        }

    }

    // Behavoir: This method removes a player piece from the bottom row
    // Exceptions: if the bottom piece is not the player's piece -> throws IllegalArgumentException
    // Returns: none
    // Parameters: column - the column to remove a peice, currToken - the current player token
    private void removePiece(int column, String currToken) {
        // check if the bottom piece of that column is empty or is the correct token
        if (!board[5][column].equals(currToken)) {
            throw new IllegalArgumentException("Not able to remove a piece");
        }
        // find the top
        int top = 0;
        while (board[top][column].equals("_")) {
            top++;
        }
        int counter = 5;
        while (counter  > top) {
            board[counter][column] = board[counter - 1][column];
            counter--;
        }
        board[top][column] = "_";
    }
    
    // Behavoir: This method allows a user to place a piece in a given column
    // Exceptions: if the given column is out of range of the board 
    //             -> throw IllegalArgumentException
    //             if the column is full -> throw IllegalArgumentException
    // Returns: none
    // Parameters: column - the inputted column to place a token, currToken - 
    //             current player's token
    private void makeMove(int column, String currToken) {
        if (column < 0 || column >= board[0].length) {
                throw new IllegalArgumentException("Invalid board position, brah :(");
        }
        if (!isEmpty(0, column)) {
            // check if column is full
            throw new IllegalArgumentException("This column is full, dawg");
        }

        // place the token correctly in the last most available row in that column
        if (isEmpty(5, column)) {
            board[5][column] = currToken;
        } else {
            int max_row = 0;
            while (isEmpty(max_row, column)) {
                max_row++;
            }
            board[max_row - 1][column] = currToken;
        }
    }

    // Behavoir: This method checks if the given spot on the board is empty or not
    // Exceptions: none
    // Returns: boolean - returns true if the spot is not occupied for either player's token,
    //                  returns false if the spot is occupied by either player's token
    // Parameters: row - the row number to check, column - the column number to check
    private boolean isEmpty(int row, int column) {
        if (board[row][column] != PLAYER_1_TOKEN && board[row][column] != PLAYER_2_TOKEN) {
            return true;
        }
        return false;
    }

    // Behavoir: This method checks the current token for the player to play
    // Exceptions: none
    // Returns: int - returns 1 if token is player 1's, returns 2 if token is player 2's,
    //          returns -1 if the game is not over
    // Parameters: token - the inputted token to check
    private int getPlayer (String token) {
        if (token.equals(PLAYER_1_TOKEN)) {
            return PLAYER_1;
        } else if (token == PLAYER_2_TOKEN) {
            return PLAYER_2;
        }

        return GAME_NOT_OVER;
    }

    // Behavoir: This method checks if there is a tie on the board
    // Exceptions: none
    // Returns: int - returns 0 if there is a tie, returns -1 if game is not over
    // Parameters: none
    private int checkTie() {
        // check for a tie
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (isEmpty(i, j)) {
                    return GAME_NOT_OVER;
                }
            }
        }
        return TIE;
    }
}
