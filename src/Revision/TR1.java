package Revision;
import java.util.Scanner;
public class TR1 {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    double x=sc.nextDouble();
    int y=(int)x;
    int a=y<<2;
    sc.nextLine();
    System.out.println("Enter your first name: ");
    String str=sc.nextLine();
    System.out.printf("%s Your original number was %.2f and shifted the integer is %d \n",str,x,a);
    }
}
