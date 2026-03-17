import java.util.Scanner;
class PowerN{
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    System.out.println("m power of n  : "+ Math.pow(n, m));
  }
}