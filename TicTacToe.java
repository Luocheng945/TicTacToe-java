import java.util.Random;
public class TicTacToe {
    private int turn = 0;
    private String pcChar;
    private boolean easyMode;
    public String[][] board = {{"1", "2", "3"}, {"4", "5", "6"}, {"7", "8", "9"}};

    Random randomGenerator = new Random();

    public int getTurn(){
        return turn;
    }
    public void printBoard(){
        System.out.println();
        for(int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void levelChoose(String level){
        if (level.equals("easy")) {
            easyMode = true;
        }
        else {
            easyMode = false;
        }
    }

    public String checkWin(String board[][]){
        for (int i = 0; i < board.length; i++){
            if (board[i][0].equals(board[i][1]) && board[i][1].equals(board[i][2])) {
                return board[i][1];
            }
            else if (board[0][i].equals(board[1][i]) && board[1][i].equals(board[2][i])) {
                return board[1][i];
            }
        }
        if (board[0][0].equals(board[1][1]) && board[1][1].equals(board[2][2])){
            return board[1][1];
        }
        else if (board[0][2].equals(board[1][1]) && board[1][1].equals(board[2][0])){
            return board[1][1];
        }
        return "none";
    }

    public boolean checkMove(int x, int y){
        if (!board[x][y].equals("X") && !board[x][y].equals("O")) {
            return true;
        }
        return false;
    }

    public void makeMove(int x, int y){
        if(turn % 2 == 1){
            board[x][y] = "X";
            turn++;
        }
        else if(turn % 2 != 1){
            board[x][y] = "O";
            turn++;
        }
    }

    public void easyAI(){
        int x;
        int y;
        if (easyMode == true) {
            while(true) {
                x = randomGenerator.nextInt(2);
                y = randomGenerator.nextInt(2);
                if (checkMove(x,y)) {
                    makeMove(x,y);
                    break;
                }
            }
        }
    }

    public void hardAI(){
        int x;
        int y;
        boolean move = false;
        if(easyMode == false){
            String boardTemp[][] = board;
            for(int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[0].length; j++) {
                    if (checkMove(i,j)) {
                        boardTemp[i][j] = pcChar;
                        if(!checkWin(boardTemp).equals("none")){
                            board[i][j] =  boardTemp[i][j];
                            move = true;
                            break;
                        }
                        boardTemp[i][j] = board[i][j];
                    }
                }
            }
            if (move == false){
                easyAI();
            }
        }
    }
}