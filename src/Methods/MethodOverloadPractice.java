package Methods;
import java.util.*;
public class MethodOverloadPractice {
    /*
    //Caluclate Areas
    static double area(double a, double b){
        return a*b;
    }
    static double area(double r){
        return Math.PI*r*r;
    }
    static double area(double a,double b, double h){
        return 0.5*(a+b)*h;
    }

    public static void main(String[] args){
        System.out.println(area(2,5));
        System.out.println(area(5));
        System.out.println(area(2,5,2));
    }

     */
    static int reverse(int a)
    {
        int rev=0;
        int r=0;
        while(a>0)
        {
            r=a%10;
            rev=rev*10+r;
            a=a/10;
        }
        return rev;
    }
    static int[] reverse(int A[])
    {
        int B[]=new int[A.length];
        for(int i=A.length-1,j=0;i>=0;i--,j++){
            B[j]=A[i];
        }
        return B;
    }
    public static void main(String[] args){
        System.out.println(reverse(143));
        int A[]={1,2,3,4,5,6};
        int result[]=reverse(A);
        System.out.println(Arrays.toString(result));
    }
}
