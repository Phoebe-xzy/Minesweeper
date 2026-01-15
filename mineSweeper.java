import java.util.Scanner;
public class mineSweeper{
    static int[][] field = new int[10][10];
    static boolean [][] reveal = new boolean[10][10];
    public static void main(String[] args){
        randomMine();
        showMine();
        
        while(hasLost() == false){
            input();
            display();
            
        }
        
        
        
        
    }
    
    public static void showMine(){
        for(int i = 0; i<field.length;i++){
            for(int j = 0; j<field[0].length;j++){
                if(field[i][j] != -1)System.out.print(field[i][j] + " ");
                else System.out.print("@ ");
            }
            System.out.println();
        }
    }
    
    public static boolean hasLost(){
        for(int i = 0; i<field.length;i++){
            for(int j = 0; j<field[0].length;j++){
                if(field[i][j] == -1 && reveal[i][j] == true){
                    System.out.print("You hit the mine!");
                    return true;
                }
            }
        }
        
        int win = 0;
        for(int i = 0; i<field.length;i++){
            for(int j = 0; j<field[0].length;j++){
                if(reveal[i][j] == true){
                    win++;
                }
            }
        }
        if(win == 90) return true;
        return false;
        
    }
    
    public static void input(){
       Scanner in = new Scanner(System.in);
       String str = in.nextLine();
       
       String[] parts = str.split(",");
       int r = Integer.parseInt(parts[0].trim());
       int c = Integer.parseInt(parts[1].trim());
    
       reveal(r,c);
       
    
       
        
    }
    
    
    public static void randomMine(){
        int mines = 10;
        int rows = field.length;
        int cols = field[0].length;
        
        int placed = 0;
        while(placed < mines){
            int r = (int)(Math.random()*rows);
            int c = (int)(Math.random()*cols);
            
            if(field[r][c] != -1){
                field[r][c] = -1;
                placed++;
            }
        }
    }

    
    public static void display(){
        for(int i = 0; i<field.length;i++){
            for(int j = 0; j<field[0].length;j++){
                
                if(field[i][j] != -1)field[i][j]= numMine(i,j);
            }
        }
        
        
        for(int i = 0; i<field.length;i++){
           for(int j = 0; j<field[0].length;j++){
               if(reveal[i][j]) {
                   if(field[i][j] != -1)System.out.print(field[i][j]+" ");
                   else System.out.print("@ ");
               }
               else System.out.print("? ");
           }
           System.out.println();
        }
    }
    
    public static int numMine(int row, int col){
        int count = 0;
        for(int r = row-1; r<=row+1;r++){
            for (int c = col-1; c<= col+1;c++){
                if(r == row && c == col) continue;
                if(r >= 0 && r<field.length && c>= 0 && c<field[0].length){
                    if(field[r][c] == -1) count++;

                }
            }
        }
        return count;
        }
    public static void reveal(int r, int c){
        if (r < 0 || c < 0 || r >= field.length || c >= field[0].length) return;
        
        if(reveal[r][c])return;
        reveal[r][c] = true;
        if(field[r][c] == 0){
            for(int i = r-1; i<= r+1; i++){
                for(int j = c-1; j<= c+1; j++){
                    if(i == r && j == c) continue;
                    if(i >= 0 && i< field.length && j>= 0 && j< field.length){
                        if(field[i][j] != -1)reveal(i,j);
                    }
                }
            }
        }
        return;
        
        
    }
    }      