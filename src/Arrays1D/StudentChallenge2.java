package Arrays1D;
import java.util.Scanner;

public class StudentChallenge2 {/*
    public static void main(String[] args){
        int A[]={5,9,6,10,12,7,3,5,4,2};
        System.out.println("Before Rotation");
        for(int x:A){ System.out.print(x+" ");}
        int temp=A[0];
        for(int i=0;i<A.length-1;i++){
            A[i]=A[i+1];
        }
        A[A.length-1]=temp;
        System.out.println();
        System.out.println("After Rotation");
        for(int x:A){
            System.out.print(x+" ");
        }
    }
    public static void main(String[] args){
        int A[]={5,9,6,10,12,7,3,5,4,2};
        System.out.println("Before Rotation");
        for(int x:A){ System.out.print(x+" ");}
        int temp=A[A.length-1];
        for(int i=A.length-1;i>0;i--){
            A[i]=A[i-1];
        }
        A[0]=temp;
        System.out.println();
        System.out.println("After Rotation");
        for(int x:A){
            System.out.print(x+" ");
        }

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=6;
        int A[]={5,9,6,10,12,7,0,0,0,0};
        for(int x:A){
            System.out.print(x+" ");
        }
        int key=sc.nextInt();
        int index=sc.nextInt();
        for(int i=n;i>index;i--){
            A[i]=A[i-1];
        }
        A[index]=key;
        for(int x:A){
            System.out.print(x+" ");
        }
    }*/

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=6;
        int A[]={5,9,6,10,12,7,0,0,0,0};
        for(int X:A){
            System.out.print(X+" ");
        }
        int index=sc.nextInt();
        for(int i=index;i<n;i++){
            A[i]=A[i+1];
        }
        for(int X:A){
            System.out.print(X+" ");
        }
    }
}
