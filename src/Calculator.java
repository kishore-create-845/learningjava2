import java.util.Scanner;

class Calculator{
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int ans =0;
        System.out.println(" enter the first number");
        int num1 = in.nextInt();
        System.out.println(" enter the second number");
        int num2 = in.nextInt();
        System.out.println("Enter the operator (+,-,*,/,%)");
        char op = in.next().trim().charAt(0);
        if (op == '+'){
            ans = num1 + num2;
        }
       else  if (op == '-'){
            ans = num1 - num2;

        }
       else if (op == '*'){
            ans = num1 *  num2;
        }
      else if ( op == '/'){
          ans = num1 / num2;

        }
System.out.println("Result =" + ans);



    }
}