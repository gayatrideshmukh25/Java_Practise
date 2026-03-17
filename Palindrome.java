import java.util.Scanner;
class Palindrome{
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int originalNum = n;
    int rev = 0 ;
    while(n!= 0){
      int num = n % 10;
      rev = rev * 10 + num;
      n = n / 10;
    }
    if(originalNum == rev){
      System.out.println("The number is a palindrome.");
    } else {
      System.out.println("The number is not a palindrome.");
    }
  }
}