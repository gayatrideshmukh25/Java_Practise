import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        System.out.println("Welcome to the Calculator!");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();
        System.out.println("Choose an operation: +, -, *, /");
        char operator = sc.next().charAt(0);
         double result = 0;
         switch(operator){
          case '+':
            result = num1 + num2;
            break;
          case '-':
            result = num1 - num2 ;
            break;
          case '*':
            result = num1 * num2;
            break;
          case '/':
            result = num1 / num2;
            break;
          default:
            System.out.println("Invalid operator!");
            return;

         }
    System.out.println("result is : " +result) ;    
    }
}