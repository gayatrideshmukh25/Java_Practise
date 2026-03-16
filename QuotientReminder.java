import java.util.Scanner;
class QuotientReminder{
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    System.out.println("Quotient of n & m : "+ (n / m));
    System.out.println("Reminder of n & m : "+ (n % m));
  }
}