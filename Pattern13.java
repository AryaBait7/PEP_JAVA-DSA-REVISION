import java.util.Scanner;

public class Pattern13 {
    public static void main(String args[]){
        System.out.println("Hello world");
        Scanner scn= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=scn.nextInt();
        
        for(int i=0;i<n;i++){

            int iCj=1;
            
            for(int j=0;j<=i;j++){

                System.out.print(iCj);
                int iCjp1= iCj * (i-j) / (j+1);
                iCj=iCjp1;
                
                   

            }
            System.out.println();
        }

       
    }
}
