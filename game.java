import java.util.Scanner;

public class game {
    public static TicTacToe game = new TicTacToe();

    public static void move(String player) {
        int xSpot;
        int ySpot;
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.print("player " + player + " please choose a spot");
            int spot = input.nextInt();
            if (spot < 4) {
                xSpot = 0;
                ySpot = spot - 1;
            } else if (spot < 7) {
                xSpot = 1;
                ySpot = spot - 4;
            } else {
                xSpot = 2;
                ySpot = spot - 7;
            }
            if (game.checkMove(xSpot, ySpot)) {
                game.makeMove(xSpot, ySpot);
                game.printBoard();
                break;
            }
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("easy or hard");
        String level = input.next();
        String levelTemp = level.toLowerCase();
        game.levelChoose(levelTemp);
        game.printBoard();
        System.out.print("Two people game or play with AI (2/AI)");
        String mode = input.next();
        if (mode.equals("2")){
            while(true){
                if(game.getTurn() == 9){
                    break;
                }

                move("1");
                if(game.checkWin(game.board).equals("X")){
                    System.out.println("Congratulations! X win!");
                    break;
                }
                else if(game.checkWin(game.board).equals("O")){
                    System.out.println("Congratulations! O win!");
                    break;
                }

                move("2");
                if(game.checkWin(game.board).equals("X")){
                    System.out.println("Congratulations! X win!");
                    break;
                }
                else if(game.checkWin(game.board).equals("O")){
                    System.out.println("Congratulations! O win!");
                    break;
                }


            }
        }
    }
}
