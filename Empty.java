import java.util.Scanner;
class Empty{
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    if(s.isEmpty()){
      System.out.println("The string is empty.");
    }
    else{
      System.out.println("The string is not empty.");
    }
   
  }
}
  