package Arrays2D;
import java.util.Scanner;
public class StudentChallenge1 {/*
    public static void main(String[] args){
        //Taking input from user and displaying 2d array
        Scanner sc=new Scanner(System.in);
        int A[][]=new int[3][3];
        for(int i=0;i<A.length;i++){
            for(int j=0;j<A[i].length;j++){
                A[i][j]=sc.nextInt();
            }
        }
        for(int x[]:A){
            for(int y:x){
                System.out.print(y+" ");
            }System.out.println();
        }
      }
    public static void main(String[] args) {
        //Matrix Addition
        int A[][]={{1,2,3},{4,5,6},{7,8,9}};
        int B[][]={{9,8,7},{6,5,4},{3,2,1}};
        int C[][]=new int[3][3];
        for(int i=0;i<A.length;i++){
            for(int j=0;j<A[i].length;j++){
                C[i][j]=A[i][j]+B[i][j];
            }
        }
        for(int x[]:C){
            for(int y:x){
                System.out.print(y+" ");
            }System.out.println();
        }
    }*/
    public static void main(String[] args){
        //Matrix Multiplication
        int A[][]={{3,5,9},{7,6,2},{4,3,5}};
        int B[][]={{1,0,0},{0,1,0},{0,0,1}};
        int C[][]=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                C[i][j]=0;
                for(int k=0;k<3;k++){
                    C[i][j]+=A[i][k]*B[k][j];
                }
            }
        }
        for(int x[]:C){
            for(int y:x){
                System.out.print(y+" ");
            }
            System.out.println();
        }
    }

}
