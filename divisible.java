import java.util.Scanner;

public class divisible{
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number : ");
    int a=sc.nextInt();
    
    if(a%5==0&&a%11==0){
      System.out.println("Number is divisible by both 5 and 11");
    }
    else{
      System.out.println("Not divisible");
    }
  }
}