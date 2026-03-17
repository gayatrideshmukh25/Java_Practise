import java.util.Scanner;
class PrimeOrNot{
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    boolean isPrime = false;
    if(n > 1){
      if (n < 2) isPrime = false;
    for (int i = 2; i <= Math.sqrt(n); i++) {
        if (n % i == 0){ isPrime = false;}
        else{
          isPrime = true;
        }
    }
  
    }
    if(isPrime){
      System.out.println("The number is prime.");
    }else{
      System.out.println("The number is not prime.");
    }
    
  }
}