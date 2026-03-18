import java.util.Scanner;
public class ArmStrongBetInterval{
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int low = sc.nextInt();
    int high = sc.nextInt();
    System.out.println("Armstrong numbers between " + low + " and " + high + ":");
    for(int i = low; i <= high; i++){
      int num = i;
      int sum = 0;
      while(num > 0){
        int digit = num % 10;
        sum += digit * digit * digit;
        num /= 10;
      }
      if(sum == i){
        System.out.println(i);
      }
    }
  }
}