package Arrays1D;

public class Practising1DArrays {
    public static void main(String[] args){
        int A[]=new int[10];

        int B[]={1,2,3,4,5};

        int C[];
        C=new int[5];

        B[2]=16;
        for(int x:B){
            System.out.print(x+" ");
        }
System.out.println();
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }
        System.out.println();System.out.println();
        for(int x:B){
            System.out.print(x+++" ");
        }System.out.println();
        for(int x:B){
            System.out.print(x+" ");
        }
        System.out.println();System.out.println();
        for(int i=0;i<B.length;i++){
            System.out.print(B[i]+++" ");
        }System.out.println();
        for(int i=0;i<B.length;i++) {
            System.out.print(B[i] + " ");
        }System.out.println();
            for(int i=0;i<C.length;i++){
                System.out.print(C[i]+++" ");
            }
        }

}
