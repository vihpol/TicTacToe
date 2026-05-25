
import java.util.Scanner;
public class TicTacToe {
    
     public static void printBoard(char[][] s){
        for(int i = 0; i<3; i++) {
            for(int j = 0; j<3; j++) {
                System.out.print(s[i][j]);
            }
            System.out.println();
             
         }
    }
    
    public static void Input(char[][] s, int box_num, char thing)
    {
        if (box_num == 1) {
            s[0][0] = thing;
        }
        if (box_num == 2) {
            s[0][1] = thing;
        }
        if (box_num == 3) {
            s[0][2] = thing;
        }
        if (box_num == 4) {
            s[1][0] = thing;
        }
        if (box_num == 5) {
            s[1][1] = thing;
        }
        if (box_num == 6) {
            s[1][2] = thing;
        }
        if (box_num == 7) {
            s[2][0] = thing;
        }
        if (box_num == 8) {
            s[2][1] = thing;
        }
        if (box_num == 9) {
            s[2][2] = thing;
        }
        
    }   
    
    
    public static boolean checkInput(int ans) {
        return ans >= 1 && ans <= 9;
    }
    
    public static boolean isInSpot(char[][] s, int num) {
        if (num == 1) {
            return s[0][0] == '-';
        }
        if (num == 2) {
            return s[0][1] == '-';
        }
        if (num == 3) {
            return s[0][2] == '-';
        }
        if (num == 4) {
            return s[1][0] == '-';
        }
        if (num == 5) {
            return s[1][1] == '-';
        }
        if (num == 6) {
            return s[1][2] == '-';
        }
        if (num == 7) {
            return s[2][0] == '-';
        }
        if (num == 8) {
            return s[2][1] == '-';
        }
        if (num == 9) {
            return s[2][2] == '-';
        }
        
        
    return true;    
    }

    public static boolean checkTie(char[][] s) {
        if ((s[0][0] != '-' 
            && s[0][1] != '-' &&  s[0][2] != '-' && s[1][0] != '-'
            && s[1][1] != '-' && s[1][2] != '-' && s[2][0] != '-'
            && s[2][1] != '-' &&  s[2][2] != '-' )) {
                return true;
            }
        return false;
    }
    public static boolean checkWin(char[][] s, char player) {
       //check rows 
       if (s[0][0] == player &&  s[0][1] == player &&  s[0][2] == player) {
           return true;
       }
       
       if (s[1][0] == player &&  s[1][1] == player && s[1][2] == player) {
           return true;
       }
       
       if (s[2][0] == player &&  s[2][1] == player &&  s[2][2] == player) {
           return true;
       }
       
       if (s[0][0] == player &&  s[1][0] == player &&  s[2][0] == player) {
           return true;
       }
       
       if (s[0][1] == player &&  s[1][1] == player && s[2][1] == player) {
           return true;
       }
       
       if (s[0][2] == player &&  s[1][2] == player &&  s[2][2] == player) {
           return true;
       }
       
       if (s[0][0] == player && s[1][1] == player && s[2][2] == player) {
           return true;
       }
       
       if (s[0][2] == player && s[1][1] == player &&  s[2][0] == player) {
           return true;
       }
    
       return false; 
    }
    
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object
        
        System.out.print("Do you want to play? (Y or N): ");
        String ans = scanner.nextLine();
        char[][] board = {{'-', '-', '-'},
                          {'-', '-', '-'}, 
                          {'-', '-', '-'} };
                          
      
        if (ans.equals("Y") || ans.equals("y")) 
        {
            System.out.print("Player 1, Choose either X or O: ");
            String ans1 = scanner.nextLine();
            String ans2 = "";
            if (ans1.equals("X")) {
                ans2 = "O";
            } else {
                ans2 = "X";
            }
            System.out.println("Ok Player 2, you are " + ans2);
            
            System.out.println();
            System.out.println("Here is the board numbered 1 through 9 ");
            
            System.out.println("1. 2. 3.");
            System.out.println("4. 5. 6.");
            System.out.println("7. 8. 9." );
           
            printBoard(board);
            System.out.println();
            
            char currentPlayer = ans1.charAt(0);
            int number = 1;
            while (true) {
                 
                 System.out.print("Player " + currentPlayer + ", Enter a number from 1 to 9: ");
                 int num = scanner.nextInt();
                 if (checkInput(num) && (isInSpot(board, num)) ) {
                      Input(board, num, currentPlayer);
                      printBoard(board);
                    //   System.out.println("Tie check: " + checkTie(board));
                      number++;
                      if (checkWin(board, currentPlayer)) {
                          System.out.println("Congrats, Player " +  currentPlayer + " has won!");
                          break;
                      } else if (checkTie(board)) {
                          System.out.println("Its a tie!");
                          break;
                      }
                 } else {
                     System.out.println("Invalid Move, Try Again!");
                     continue;
                 }
                 
                 if (number % 2 == 0) {
                     currentPlayer = ans2.charAt(0);
                 } else {
                     currentPlayer = ans1.charAt(0);
                 }
                 
                 
            
                //  int num1 =  scanner.nextInt();
                //  Input(board, num1, ans2.charAt(0));
                //  if (isInSpot(board, num1)) {
                //       printBoard(board);
                //  } else {
                //       System.out.print("Player 2, Enter a number from 1 to 9: ");
                //  }

            }
            
           
            
  
        } else {
            System.out.println("Have a good day");
        }
           
         
            
        }

}
