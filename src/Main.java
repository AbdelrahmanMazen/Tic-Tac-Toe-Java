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

    public static void switchTurn() {
        if (turn.equals(x)) {
            turn = o;
        } else {
            turn = x;
        }
    }

    public static void printCurrentTurn() {
        System.out.printf("Turn of (%s)\n", turn);
    }

    public static void win(){
        for(String[]row : boardCells){
            if (!row[0].equals("-") && row[0].equals(row[1]) && row[1].equals(row[2])) {
                System.out.printf("Winner is %s!",row[0]);
                System.exit(0);
            }
        }
        for (int i = 0; i < 3; i++) {
            if (!boardCells[0][i].equals("-")
                && boardCells[0][i].equals(boardCells[1][i])
                && boardCells[0][i].equals(boardCells[2][i]))
            {
                System.out.printf("Winner is %s!",boardCells[0][i]);
                System.exit(0);
            }
        }
        if (!boardCells[1][1].equals("-") &&
                boardCells[0][0].equals(boardCells[1][1]) &&
                boardCells[1][1].equals(boardCells[2][2])) {
            System.out.printf("Winner is %s!", boardCells[1][1]);
            System.exit(0);
        }

        if (!boardCells[1][1].equals("-") &&
                boardCells[0][2].equals(boardCells[1][1]) &&
                boardCells[1][1].equals(boardCells[2][0])) {
            System.out.printf("Winner is %s!", boardCells[1][1]);
            System.exit(0);
        }
    }
    //Making Moves
    public static void makingMove(String location){
        int row = Character.getNumericValue( location.charAt(0));
        int column = Character.getNumericValue( location.charAt(1));
        boardCells[row-1][column-1] = String.valueOf(turn);
    }
    //Main Method
    public static void main(String[] args) {
        //Declaring Scanner input
        Scanner input  = new Scanner(System.in);

        //Starting Game
        gameBoard();
        String location = "";
        System.out.print("Who's Turns (X or O): ");
        turn = input.next().toUpperCase();
        while (!location.equalsIgnoreCase("exit")){
            printCurrentTurn();
            System.out.print("Enter Location(Row | Column): ");
            location = input.next();
            if (location.equalsIgnoreCase("exit")) break;
            makingMove(location);
            switchTurn();
            gameBoard();
            win();
        }
    }
}
