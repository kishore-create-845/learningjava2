import java.util.Scanner;

public class Countnums {
     public static void main(String[] args) {

       /* int n = 16513;
         int count = 0;
         while(n>0){
             int rem = n % 10;
             if (rem == 4){
                 count++;
             }
              n = n/10;

         }
           System.out.println(count);*/
         // reverese number

         int num =  987654;
         int ans = 0;
         while ( num>0){
             int rem = num %10;
             num /= 10;
             ans = ans * 10 + rem;

         }
             System.out.println(ans);
    }
}
