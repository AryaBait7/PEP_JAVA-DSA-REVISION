import java.util.Scanner;

public class Pattern8 {
     public static void main(String args[]){
       
        Scanner scn= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=scn.nextInt();
        

        // Method-1)

        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
                
        //         if(i+j == n+1){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print("-");
        //         }
        //     }
        //     System.out.println();
        // }


        // Method 2 using nst/nsp logic

        int fsp=n-1;
        int bsp=0;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=fsp;j++){
                System.out.print("-");
            }
            fsp--;
            System.out.print("*");
            for(int j=1;j<=bsp;j++){
                System.out.print("-");
            }
            bsp++;

            System.out.println();
        }

       
    }
}
