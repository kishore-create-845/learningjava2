import java.lang.classfile.instruction.SwitchCase;
import java.util.Scanner;

public class Practiceprblm {
    public static void main(String[] args) {

       /* Scanner sc = new Scanner(System.in);
        System.out.print("How many Fibonacci numbers? ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive number");
            return;
        }

        long first = 0;
        long second = 1;

        System.out.print("Fibonacci Series: ");

        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                System.out.print(first + " ");
            } else if (i == 2) {
                System.out.print(second + " ");
            } else {
                long next = first + second;
                System.out.print(next + " ");
                first = second;
                second = next;
            }
        }

        System.out.println();
        sc.close(); */
      /*  Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if ( n <= 0){
            System.out.println(" Enter Positive Number:");
        }
            int a = 0;
            int b = 1;

            for (int i = 2; i <=n ; i++) {
                int  next = a + b ;
                a = b;
                b = next;
                System.out.println(b);*/
    }
    //count numbers

    //public class Main {
    //  public static void main(String[] args) {
            /*    int n = 4336;
                String s = String.valueOf(n);           // or "" + n
                int count = 0;

                for (char c : s.toCharArray()) {
                    if (c == '3') {
                        count++;
                    }
                }

                System.out.println("Number of digit 3 = " + count);
                //or one-liner:
                 System.out.println(("" + n).chars().filter(ch -> ch == '3').count());
            }*/
    // count numbers
    //
      /*   int count = 0;
        int n = 4400;
        while (n > 0) {
            int rem = n % 10;
            if (rem == 4) {
                count++;
            }
            n= n/ 10;
        }
        System.out.println(count);  */

       /* int ans = 0;
        int num = 43567;
        while (num > 0) {
            int rem = num % 10;
            num = num / 10;
            ans = ans * 10 + rem;
        }

 }       System.out.println(ans);*/
}





