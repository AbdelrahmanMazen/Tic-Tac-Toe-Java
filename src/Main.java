import java.util.Scanner;
public class Main {
    static String x = "X";
    static String o = "O";
    static String turn;
    static String[][] boardCells = {{"-","-","-"},
                                    {"-","-","-"},
                                    {"-","-","-"}};
    //Game Board
    public static void gameBoard(){
        //Board Printing Logic
        for(String[]cell : boardCells){
            for (String element : cell){
                System.out.print(" | " + element);
            }
            System.out.println(" |");
        }
    }

    //Making Moves
    public static boolean makingMove(String location){
        //Checking if the values are numbers
        if (!Character.isDigit(location.charAt(0)) || !Character.isDigit(location.charAt(1))) {
            System.out.println("Input must be numbers only! Try again.");
            return false;
        }

        int row = Character.getNumericValue(location.charAt(0));
        int column = Character.getNumericValue(location.charAt(1));

        // Checking from 1 to 3 to adjust wrong input/length
        if (row < 1 || row > 3 || column < 1 || column > 3 || !boardCells[row-1][column-1].equals("-")) {
            System.out.println("Invalid Move! Try again.");
            return false;
        }

        boardCells[row-1][column-1] = turn;
        return true;
    }

    //Turns Logic
    public static void switchTurn() {
        if (turn.equals(x)) {
            turn = o;
        } else {
            turn = x;
        }
    }

    //Turn Message
    public static void printCurrentTurn() {
        System.out.printf("Turn of (%s)\n", turn);
    }

    //Win - Draw Logic
    public static void win(){
        //Horizontal Win logic
        for(String[]row : boardCells){
            if (!row[0].equals("-") && row[0].equals(row[1]) && row[1].equals(row[2])) {
                System.out.printf("Winner is %s!",row[0]);
                System.exit(0);
            }
        }

        //Vertical Win logic
        for (int i = 0; i < 3; i++) {
            if (!boardCells[0][i].equals("-")
                && boardCells[0][i].equals(boardCells[1][i])
                && boardCells[0][i].equals(boardCells[2][i]))
            {
                System.out.printf("Winner is %s!",boardCells[0][i]);
                System.exit(0);
            }
        }
        //Top Left - Bottom Right Win logic
        if (!boardCells[1][1].equals("-") &&
                boardCells[0][0].equals(boardCells[1][1]) &&
                boardCells[1][1].equals(boardCells[2][2])) {
            System.out.printf("Winner is %s!", boardCells[1][1]);
            System.exit(0);
        }

        //Top Right - Bottom Left Win logic
        if (!boardCells[1][1].equals("-") &&
                boardCells[0][2].equals(boardCells[1][1]) &&
                boardCells[1][1].equals(boardCells[2][0])) {
            System.out.printf("Winner is %s!", boardCells[1][1]);
            System.exit(0);
        }

        //Draw Logic
        boolean full = true;
        for (String[] row : boardCells) {
            for (String cell : row) {
                if (cell.equals("-")) {
                    full = false;
                    break;
                }
            }
        }
        if (full) {
            System.out.println("It's a Draw!");
            System.exit(0);
        }
    }

    //Main Method --> Game
    public static void main(String[] args) {
        //Declaring Scanner input
        Scanner input  = new Scanner(System.in);

        //Starting Game
        System.out.println("Instructions: Use the matrices laws to play!");
        gameBoard();

        String location = "";
        System.out.print("Who's Turns (X or O): ");
        turn = input.next().toUpperCase();

        while (!location.equalsIgnoreCase("exit")){
            printCurrentTurn();

            System.out.print("Enter Location(Row | Column): ");
            location = input.next();

            if (location.equalsIgnoreCase("exit")) break;

            if (location.length() < 2) {
                System.out.println("Please enter two digits (e.g., 11)");
                continue;
            }

            if (makingMove(location)) {
                gameBoard();
                win();
                switchTurn();
            }
        }
    }
}
