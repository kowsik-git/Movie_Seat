package Movie_Seat;
import java.util.*;
public class Ticket{
public static void main(String[] args){
    System.out.println("MultiThreading");
    Scanner sc=new Scanner(System.in);
     System.out.println("");
    System.out.println("[0] --> Avaliable Seats ");
    System.out.println("[1] --> Booked Seats ");
    System.out.println("=====================");
System.out.println(" ________________");
System.out.println("|    Screen      |");
System.out.println("|________________|");
 System.out.println("");
    int [][] se=new int[5][5];
    for(int i=0;i<se.length;i++){
        for(int j=0;j<se.length;j++){
            System.out.print("["+se[i][j]+"]"+ " ");
        }
        System.out.println();
    }
    System.out.print("How many person :  ");
    int num=sc.nextInt();
 for (int k = 0; k < num; k++) {

            System.out.print("Enter row (0-4): ");
            int i = sc.nextInt();

            System.out.print("Enter column (0-4): ");
            int j = sc.nextInt();

            if (i >= 0 && i < 5 && j >= 0 && j < 5) {

                if (se[i][j] == 0) {
                    se[i][j] = 1;
                    System.out.println("Seat Booked Successfully!");
                } else {
                    System.out.println("Seat Already Booked!");
                    k--;
                }

            } else {
                System.out.println("Invalid Seat!");
                k--;
            }
        }

        
        System.out.println("\nUpdated Seat Layout:");

        for (int i = 0; i < se.length; i++) {
            for (int j = 0; j < se[i].length; j++) {
                System.out.print("[" + se[i][j] + "] ");
            }
            System.out.println();
        }

        sc.close();
    }
}
