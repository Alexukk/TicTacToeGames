import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Game();
    }

    public static void Game(){
        Scanner input = new Scanner(System.in);
        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };
        System.out.println("This is a tic tac toe game. Enter coordinates from 0 to 2.");
        System.out.println("Enter -1 to exit the game.");

        displayBoard(board);

        boolean isPlayer1 = true;
        int movesCount = 0;

        while (true){
            char player = isPlayer1 ? 'X' : 'O';
            boolean moveValid = false;


            System.out.printf("\nIt's Player %c's turn.\n", player);

            int columnNum;
            int rowNum;

            try {

                System.out.print("Enter coordinates Row: ");
                rowNum = input.nextInt();
                System.out.print("Enter coordinates Column: ");
                columnNum = input.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers.");
                input.next();
                continue;
            }



            if (rowNum == -1 || columnNum == -1) {
                System.out.println("Game finished.");
                break;
            }


            if (rowNum < 0 || rowNum > 2 || columnNum < 0 || columnNum > 2){
                System.out.println("Enter valid coordinates (0 to 2)!");
                continue;
            }


            if(board[rowNum][columnNum] != '-') {
                System.out.println("This cell is already taken!");
                continue; // Не перемикаємо гравця
            }


            board[rowNum][columnNum] = player;
            movesCount++;
            moveValid = true;


            displayBoard(board);

            char winner = WinCheck(board);
            if (winner != 'N'){
                System.out.printf("Player '%c' won the game!", winner);
                break;
            }

            if (movesCount == 9) {
                System.out.println("It's a draw (tie)!");
                break;
            }


            if (moveValid) {
                isPlayer1 = !isPlayer1;
            }
        }
        input.close();
    }


    public static void displayBoard(char[][] board) {
        System.out.println("  0 1 2 ");
        for (int r = 0; r < board.length; r++) {
            System.out.print(r + "|");
            for (int c = 0; c < board[r].length; c++) {
                System.out.print(board[r][c] + "|");
            }
            System.out.println();
        }
    }


    public static char WinCheck(char[][] data){
        for (char[] row : data){
            if (row[0] == row[1] && row[1] == row[2] && row[0] != '-'){
                return row[0];
            }
        }


        for (int c = 0; c < 3; c++) {
            if (data[0][c] == data[1][c] && data[1][c] == data[2][c] && data[0][c] != '-') {
                return data[0][c];
            }
        }


        if (data[0][0] == data[1][1] && data[1][1] == data[2][2] && data[0][0] != '-'){
            return data[0][0];
        }

        else if (data[0][2] == data[1][1] && data[1][1] == data[2][0] && data[0][2] != '-') {
            return data[0][2];
        }


        return 'N';
    }
}