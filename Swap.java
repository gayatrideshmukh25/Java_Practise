import java.util.Scanner;
class Swap{
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    System.out.println("before swapping: "+ n + " "+ m);
    n = n ^ m;
    m = n ^ m;
    n = n ^ m;
    // int temp = n;
    // n = m;
    // m = temp;
    System.out.println("after swapping: "+ n + " "+ m);
    
  }
}