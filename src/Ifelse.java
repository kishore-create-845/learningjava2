import java.util.Scanner;

public class Ifelse {
    public static void main(String[] args) {
        /*
        syntax of if statement
        if (boolean expresion T ot F ){Scanner input = new Scanner(System.in);
        // body
         }
         else {
         // do this
         }*/

        System.out.println(" enter your salary;");
        Scanner input = new Scanner(System.in);
int salary = input.nextInt();
int newsalary;
        if (salary>24000){
           newsalary = salary+2000;

        } else if (salary <24000) {
           newsalary = salary+1000;


        }
        else {
            newsalary = salary+500;
        }
        System.out.println("newsalary = " + newsalary);
    }
}
