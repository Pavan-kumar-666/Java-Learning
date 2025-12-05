package Arrays2D;

public class Practice {
    public static void main(String[] args){
        int A[][]=new int[5][5];

        int B[][]={{1,2,3},{4,5,6},{7,8,9}};

        int C[][];
        C=new int[5][5];

        int []D[]=new int[5][5];

        for(int i=0;i<B.length;i++){
            for(int j=0;j<B[i].length;j++){
                System.out.print(B[i][j]+" ");
            }System.out.println();
        }
        for(int x[]:B){
            for(int y:x){
                System.out.print(y+" ");
            }System.out.println();
        }

        int P[][];
        P=new int[3][];
        P[0]=new int[3];
        P[1]=new int[4];
        P[2]=new int[5];
        for(int x[]:P){
            for(int y:x){
                System.out.print(y+" ");
            }System.out.println();
        }



    }
}
