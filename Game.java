import java.util.*;

class Game {
    public static boolean isValid(int i, int j, char[][] mat) {
        return i >= 0 && i < 3 && j >= 0 && j < 3 && mat[i][j]=='#';
    }

    public static boolean isGameOver(char[][] mat, char symbol) {
        String pattern = symbol + "" + symbol + "" + symbol;

        //here i've created a winning pattern and cheking if it is present in the matrix 
        for (int i = 0; i < 3; i++) {
            String str1 = "", str2 = "";
            for (int j = 0; j < 3; j++) {
                str1 += mat[i][j];
                str2 += mat[j][i];
            }
            if (str1.equals(pattern) || str2.equals(pattern)) {
                return true;
            }
        }

        String dia1 = mat[0][0] + "" + mat[1][1] + "" + mat[2][2];
        String dia2 = mat[0][2] + "" + mat[1][1] + "" + mat[2][0];

        if (dia1.equals(pattern) || dia2.equals(pattern)) {
            return true;
        }
        return false;
    }

    public static void printMat(char[][] mat) {
        //this one prints the matrix 
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("== RULES ==");
            System.out.println(
                    "1. In your turn you have to choose a valid index and fill it with your symbol as long as you have a three matchig characters");
            System.out.println("2. Indices have lie within the range (0<=i<3 , 0<=j<3)");
            System.out.println("Enter Player 1 name : ");
            String p1 = sc.nextLine();
            System.out.println("Enter Player 2 name : ");
            String p2 = sc.nextLine();
            char mat[][] = new char[3][3];
            for (char[] arr : mat)
                Arrays.fill(arr, '#');
            boolean gameOn = true;
            boolean toggle = true;
            int moves = 0;

            //here i'm making the loop run till no player has won
            while (gameOn) {
                printMat(mat);
                System.out.println();
                String currentPlayer = (toggle ? p1 : p2);
                System.out.print(currentPlayer + " Enter your index : ");
                int i = sc.nextInt(), j = sc.nextInt();
                // i'm checking if the input indices are valid , then procees further
                if (isValid(i, j,mat)) {
                    char symbol = toggle ? 'X' : 'O';
                    mat[i][j] = symbol;
                    //here i'm checking if some player has won , if yes , i'm printing his name 
                    if (isGameOver(mat, symbol)) {
                        printMat(mat);
                        System.out.println(currentPlayer + "Won!!");
                        System.out.println("-------------------------------------");
                        break;
                    }
                    //i'm checking moves for the tie case , if the grid has filled up the moves count reaches to 9
                    moves++;
                    if (moves == 9) {
                        System.out.println("GAME TIED!!");
                        break;
                    }
                    //here i'm toggling the boolean to change the player
                    toggle = !toggle;
                } else {
                    System.out.println("Invalid move");
                    moves--;
                    continue;
                }
            }
        }
    }
}