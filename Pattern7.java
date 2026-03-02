import java.util.Scanner;

public class Pattern7 {
     public static void main(String args[]){
        
        Scanner scn= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=scn.nextInt();

        // int sp=0;
        
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=sp;j++){
        //         System.out.print("-");
        //     }
        //     System.out.println("*");
        //     sp++;
        // }

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==j){
                    System.out.print("*");
                }
                else{
                    System.out.print("-");
                }
            }
            System.out.println();
        }

       
    }
}
