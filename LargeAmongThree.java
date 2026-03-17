import java.util.Scanner;
class LargeAmongThree{
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    int p = sc.nextInt();
    if(n > m && n > p){
      System.out.println(n + " is the largest.");
    }
    else if(m > n && m > p){
      System.out.println(m + " is the largest.");
    }
    else{
      System.out.println(p + " is the largest.");
    }
  }
}
  