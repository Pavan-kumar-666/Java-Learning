package Loops;
import java.util.Scanner;
//pattern 2.1
/*
public class Pattern2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}

//pattern 2.2
public class Pattern2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count =1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){

                System.out.print(count+" ");
                count++;
            }
            System.out.println();
        }
    }
}

//Pattern 2.3
public class Pattern2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){

                System.out.print("* ");

            }
            System.out.println();
        }
    }
}
*/
//Pattern 2.4
public class Pattern2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            for(int j=1;j<=n-i;j++){

                System.out.print(j+" ");

            }
            System.out.println();
        }
    }
}