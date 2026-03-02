import java.util.Scanner;

public class Pattern10 {
    public static void main(String args[]) {

        Scanner scn = new Scanner(System.in);
        System.out.print("Enter a number:");
        int n = scn.nextInt();

        int osp = n / 2;
        int isp = -1;

        for (int i = 1; i <= n; i++) {


            for(int j=1;j<=osp;j++){
                System.out.print("-");
               }
            System.out.print("*"); 

            for(int j=1;j<=isp;j++){
                System.out.print("-");
               }
             
              
               if(i>1 && i<n){
                System.out.print("*");
               }


            if(i<=n/2){
                osp--;
                isp=isp+2;
            }
            else{
               osp++;
               isp=isp-2;
            }

            System.out.println();
        }

    }
}
