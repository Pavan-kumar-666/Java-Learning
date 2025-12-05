package Arrays1D;
import java.util.*;
public class StudentChallenge3 {
    public static void main(String[] args) {/*

    //Copying an Array

        int A[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int B[] = new int[10];
        for (int i = 0; i < A.length; i++) {
            B[i] = A[i];
        }
        for(int X:A){
            System.out.print(X+" ");
        }System.out.println();
        for(int X:B){
            System.out.print(X+" ");
        }


        //Reverse Copying an Array

        int A[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int B[] = new int[10];
        for(int i=0;i<A.length;i++){
            B[A.length-i-1]=A[i];
        }for(int X:B){
            System.out.print(X+" ");
        }

        //Increasing size of array


        int A[]={8,6,10,9,2};
        for(int X:A){System.out.print(X+" ");}
        System.out.println();
        int B[]=new int[A.length*2];
        for(int i=0;i<A.length;i++){
            B[i]=A[i];
        }
        A=B;
        B=null;

        for(int X:A){
            System.out.print(X+" ");
        }*/

        //Another way of copying

        int A[]={1,2,3,4,5,6,7,8,9,10};
        int B[]=new int[10];
        System.arraycopy(A, 0, B, 0, A.length);
        int C[]=Arrays.copyOf(A,15);
        for(int X:B){
            System.out.print(X+" ");
        }System.out.println();
        for(int X:C){
            System.out.print(X+" ");
        }
    }
}