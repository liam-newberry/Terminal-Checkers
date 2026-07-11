import java.util.Scanner;

public class CheckersTester {
   public static void main(String[] args) {
      Checkers c = new Checkers();
      c.runGame();
   }
}

class Checkers {
   private int[][] board;
   private boolean turn;
   private final Scanner INPUT;
   
   public Checkers() {
      board = new int[8][8];
      turn = true;
      INPUT = new Scanner(System.in);

      initializeBoard();
   }

   public void runGame() {
      while (whoWonGame() == 0) {
         clearScreen();
         Colors.printColoredText(turn ? Colors.RED : Colors.CYAN, "Player " + (turn ? "1's" : "2's"));
         System.out.println(" turn!");

         displayBoard();
         doPlayerMove(getPlayerMove());
         changeTurn();
      }

      displayBoard();
      displayWinner();
   }

   private MoveQueue getPlayerMove() {
      MoveQueue mq;

      System.out.print("What is your next move? ");
      mq = createMoveQueue(INPUT.nextLine());

      while (!mq.isValidMove()) {
         System.out.println("Invalid move");
         System.out.print("What is your next move? ");
         mq = createMoveQueue(INPUT.nextLine());
      }

      return mq;
   }

   private void doPlayerMove(MoveQueue mq) {
      board = mq.getBoard();
   }

   private int whoWonGame() {
      boolean p1HasMove = false;
      boolean p2HasMove = false;

      for (int row = 0; row < 8; row++) {
         for (int col = 0; col < 8; col++) {
            switch (board[row][col]) {
               case 1,3 -> p1HasMove = p1HasMove || hasMove(row, col);
               case 2,4 -> p2HasMove = p2HasMove || hasMove(row, col);
            }
         }
      }

      if (!p1HasMove) return 2;
      else if (!p2HasMove) return 1;

      else return 0;
   }

   private boolean hasMove(int row, int col) {
      switch (board[row][col]) {
         case 1,3: {
            return (isEqualTeam(row+1, col+1, 0) || isEqualTeam(row+1, col-1, 0)  ||  // normal move
                   (isEqualTeam(row+2, col+2, 0) && isEqualTeam(row+1, col+1, 2)) ||  // jump right
                   (isEqualTeam(row+2, col-2, 0) && isEqualTeam(row+1, col-1, 2)) ||  // jump left
                   (board[row][col] == 3 && (                                                    // if king
                   (isEqualTeam(row-1, col+1, 0) || isEqualTeam(row-1, col-1, 0)) ||  // backwards normal move
                   (isEqualTeam(row-2, col+2, 0) && isEqualTeam(row-1, col+1, 2)) ||  // jump right
                   (isEqualTeam(row-2, col-2, 0) && isEqualTeam(row-1, col-1, 2))))); // jump left
         } case 2,4: {
            return (isEqualTeam(row-1, col+1, 0) || isEqualTeam(row-1, col-1, 0)  ||  // normal move
                   (isEqualTeam(row-2, col+2, 0) && isEqualTeam(row-1, col+1, 1)) ||  // jump right
                   (isEqualTeam(row-2, col-2, 0) && isEqualTeam(row-1, col-1, 1)) ||  // jump left
                   (board[row][col] == 4 && (                                                    // if king
                   (isEqualTeam(row+1, col+1, 0) || isEqualTeam(row+1, col-1, 0)) ||  // backwards normal move
                   (isEqualTeam(row+2, col+2, 0) && isEqualTeam(row+1, col+1, 1)) ||  // jump right
                   (isEqualTeam(row+2, col-2, 0) && isEqualTeam(row+1, col-1, 1))))); // jump left
         }
      }

      return false;
   }

   private boolean isEqualTeam(int row, int col, int team) {
      if (row < 0 || row > 7 || col < 0 || col > 7) return false;

      switch (team) {
         case 0: return board[row][col] == 0;
         case 1: return board[row][col] == 1 || board[row][col] == 3;
         case 2: return board[row][col] == 2 || board[row][col] == 4;
         
      }

      return false;
   }

   private void displayWinner() {
      clearScreen();

      for (int i = 0; i < 9; i++) {
         Colors.printHighlightColoredText((i % 2 == 0 ? Colors.HIGHLIGHT_WHITE : Colors.HIGHLIGHT_BLACK), 
                                          "", "  ");
      }
      System.out.println();

      Colors.printHighlightColoredText((Colors.HIGHLIGHT_BLACK), "", "  ");

      if (whoWonGame() == 1) {
         Colors.printHighlightColoredText(Colors.HIGHLIGHT_WHITE, Colors.RED, "Player 1 Wins!");
      } else {
         Colors.printHighlightColoredText(Colors.HIGHLIGHT_WHITE, Colors.CYAN, "Player 2 Wins!");
      }
      
      Colors.printHighlightColoredText((Colors.HIGHLIGHT_BLACK), "", "  ");
      System.out.println();

      for (int i = 0; i < 9; i++) {
         Colors.printHighlightColoredText((i % 2 == 0 ? Colors.HIGHLIGHT_WHITE : Colors.HIGHLIGHT_BLACK), 
                                          "", "  ");
      }
      System.out.println();
   }
   
   private void initializeBoard() {
      for (int row = 0; row < 3; row++) {
         for (int col = (row + 1) % 2; col < 8; col += 2) {
            board[row][col] = 1;
         }
      }
      
      for (int row = 5; row < 8; row++) {
         for (int col = (row + 1) % 2; col < 8; col += 2) {
            board[row][col] = 2;
         }
      }
   }
   
   private void displayBoard() {
      Colors.printHighlightColoredText(Colors.HIGHLIGHT_GREEN,Colors.PURPLE,"  ");
      for (char c = 'A'; c <= 'H'; c++) {
         Colors.printHighlightColoredText(Colors.HIGHLIGHT_GREEN, Colors.PURPLE, c + " ");
      }
      Colors.printHighlightColoredText(Colors.HIGHLIGHT_GREEN,Colors.PURPLE,"  ");
      System.out.println();
      
      for (int row = 0; row < 8; row++) {
         Colors.printHighlightColoredText(Colors.HIGHLIGHT_GREEN, Colors.PURPLE, 8 - row + " ");
         for (int col = 0; col < 8; col++) {
            printTile(row, col);
         }
         Colors.printHighlightColoredText(Colors.HIGHLIGHT_GREEN,Colors.PURPLE," " + (8 - row));
         System.out.println();
      }

      Colors.printHighlightColoredText(Colors.HIGHLIGHT_GREEN,Colors.PURPLE,"  ");
      for (char c = 'A'; c <= 'H'; c++) {
         Colors.printHighlightColoredText(Colors.HIGHLIGHT_GREEN, Colors.PURPLE, c + " ");
      }
      Colors.printHighlightColoredText(Colors.HIGHLIGHT_GREEN,Colors.PURPLE,"  ");
      System.out.println();
   }

   private void clearScreen() { 
      System.out.print("\n".repeat(50));
   }

   private void printTile(int row, int col) {
      String highlight = (row + col) % 2 == 0 ? Colors.HIGHLIGHT_WHITE : Colors.HIGHLIGHT_BLACK;
      switch (board[row][col]) {
         case 0 -> Colors.printHighlightColoredText(highlight, Colors.WHITE, "  ");
         case 1 -> Colors.printHighlightColoredText(highlight, Colors.RED,   "()"); 
         case 2 -> Colors.printHighlightColoredText(highlight, Colors.CYAN,  "()");
         case 3 -> Colors.printHighlightColoredText(highlight, Colors.RED,   "{}"); 
         case 4 -> Colors.printHighlightColoredText(highlight, Colors.CYAN,  "{}");
      }
   }

   private void changeTurn() {
      turn = !turn;
   }

   private MoveQueue createMoveQueue(String move) {
      return new MoveQueue(move, board, turn);
   }
}

class Colors {
   public final static String BLACK =  "\u001B[30m";
   public final static String RED =    "\u001B[31m";
   public final static String GREEN =  "\u001B[32m";
   public final static String YELLOW = "\u001B[33m";
   public final static String BLUE =   "\u001B[34m";
   public final static String PURPLE = "\u001B[35m";
   public final static String CYAN =   "\u001B[36m";
   public final static String WHITE =  "\u001B[37m";

   public static final String HIGHLIGHT_BLACK  = "\u001B[40m";
   public static final String HIGHLIGHT_RED    = "\u001B[41m";
   public static final String HIGHLIGHT_GREEN  = "\u001B[42m";
   public static final String HIGHLIGHT_YELLOW = "\u001B[43m";
   public static final String HIGHLIGHT_BLUE   = "\u001B[44m";
   public static final String HIGHLIGHT_PURPLE = "\u001B[45m";
   public static final String HIGHLIGHT_CYAN   = "\u001B[46m";
   public static final String HIGHLIGHT_WHITE  = "\u001B[47m";

   public final static String RESET =  "\u001B[0m";
   /**
   returns a string back with color safely applied
   color parameter should recieve something such as Colors.RED
   */
   public static String getColoredText(String color, String text) {
      return color + text + Colors.RESET;
   }
   /**
   prints text with a specified color
   color parameter should recieve something such as Colors.RED
   */
   public static void printColoredText(String color, String text) {
      System.out.print(getColoredText(color,text));
   }

   public static void printHighlightColoredText(String highlight, String color, String text) {
      System.out.print(highlight + getColoredText(color,text));
   }
}

final class MoveQueue {
   private Node head;
   private final String MOVE;
   private final int[][] BOARD;
   private final boolean TURN;

   private class Node {
      public Node(int[] item) {
         this.item = item;
      }
      public int[] item;
      public Node next = null;
   }

   public MoveQueue(String move, int[][] board, boolean turn) {
      head = null;
      this.MOVE = move.toUpperCase().strip();
      this.BOARD = new int[8][8];
      for (int row = 0; row < 8; row++) this.BOARD[row] = board[row].clone();
      this.TURN = turn;
   }

   private void enqueue(int[] item) {
      if (isEmpty()) head = new Node(item);
      else getBottom().next = new Node(item);
   }

   private int[] dequeue() {
      if (isEmpty()) return new int[]{-1,-1};
      
      Node temp = head;
      head = head.next;
      return temp.item;
   }

   private int[] peek() {
      return head.item;
   }

   private boolean isEmpty() {
      return head == null;
   }

   private int size() {
      Node temp = head;
      int count = 0;

      while (temp != null) {
         temp = temp.next;
         count++;
      }

      return count;
   }

   private Node getBottom() {
      if (isEmpty()) return null;

      Node temp = head;
      while (temp.next != null) temp = temp.next;
      return temp;
   }

   public boolean isValidMove() {
      try {
         enqueueMove();
         if (size() < 2) return false;

         while (size() >= 2) {
            int[] piece = dequeue();
            int[] jump = peek();

            if (!isValidPiece(piece) || !isValidJump(piece, jump)) return false;
            
            BOARD[jump[0]][jump[1]] = BOARD[piece[0]][piece[1]];
            BOARD[piece[0]][piece[1]] = 0;
            
            if (Math.abs(jump[0] - piece[0]) == 2) {
               BOARD[(jump[0] + piece[0]) / 2][(jump[1] + piece[1]) / 2] = 0;
            }
            
            if (getTileType(jump) == 1 && jump[0] == 7) BOARD[jump[0]][jump[1]] = 3;
            else if (getTileType(jump) == 2 && jump[0] == 0) BOARD[jump[0]][jump[1]] = 4;
         }

      } catch (Exception e) {
         return false;
     }

      return true;
   }

   private void enqueueMove() {
      String m = MOVE;
      while (m.length() != 0) {
         enqueue(convertPosition(m.substring(0,2)));

         if (m.length() == 2) break;
         else m = m.substring(3);
      }
   }

   private boolean isValidPiece(int[] piece) {      
      switch (TURN ? 1 : 2) {
         case 1 -> {
            return getTileType(piece) == 1 || getTileType(piece) == 3;
         }
         case 2 -> {
            return getTileType(piece) == 2 || getTileType(piece) == 4;
         }
      }

      return false;
   }

   private boolean isValidJump(int[] piece, int[] jump) {
      switch (getTileType(piece)) {
         case 1 -> {
            if (Math.abs(piece[1] - jump[1]) == 1 && piece[0] - jump[0] == -1) {
               return getTileType(jump) == 0;
            } else if (Math.abs(piece[1] - jump[1]) == 2 && piece[0] - jump[0] == -2) {
               int[] jumpedPiece = {piece[0] + 1, (piece[1] + jump[1]) / 2};
               return getTileType(jump) == 0 && 
                     (getTileType(jumpedPiece) == 2 || getTileType(jumpedPiece) == 4);
            } else return false;
         }
         case 2 -> {
            if (Math.abs(piece[1] - jump[1]) == 1 && piece[0] - jump[0] == 1) {
               return getTileType(jump) == 0;
            } else if (Math.abs(piece[1] - jump[1]) == 2 && piece[0] - jump[0] == 2) {
               int[] jumpedPiece = {piece[0] - 1, (piece[1] + jump[1]) / 2};
               return getTileType(jump) == 0 && 
                     (getTileType(jumpedPiece) == 1 || getTileType(jumpedPiece) == 3);
            } else return false;
         }
         case 3 -> {
            if (Math.abs(piece[1] - jump[1]) == 1 && Math.abs(piece[0] - jump[0]) == 1) {
               return getTileType(jump) == 0;
            } else if (Math.abs(piece[1] - jump[1]) == 2 && Math.abs(piece[0] - jump[0]) == 2) {
               int[] jumpedPiece = {(jump[0] + piece[0]) / 2, (jump[1] + piece[1]) / 2};
               return getTileType(jump) == 0 && 
                     (getTileType(jumpedPiece) == 2 || getTileType(jumpedPiece) == 4);
            } else return false;
         }
         case 4 -> {
            if (Math.abs(piece[1] - jump[1]) == 1 && Math.abs(piece[0] - jump[0]) == 1) {
               return getTileType(jump) == 0;
            } else if (Math.abs(piece[1] - jump[1]) == 2 && Math.abs(piece[0] - jump[0]) == 2) {
               int[] jumpedPiece = {(jump[0] + piece[0]) / 2, (jump[1] + piece[1]) / 2};
               return getTileType(jump) == 0 && 
                     (getTileType(jumpedPiece) == 1 || getTileType(jumpedPiece) == 3);
            } else return false;
         }
      }

      return false;
   }

   private int getTileType(int[] piece) {
      return BOARD[piece[0]][piece[1]];
   }

   private int[] convertPosition(String position) {
      return new int[]{8 - (position.charAt(1) - '0'), position.charAt(0) - 'A'};
   }

   public int[][] getBoard() {
      return BOARD;
   }
}