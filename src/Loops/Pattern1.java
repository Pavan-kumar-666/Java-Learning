package Loops;
/*
//pattern 1.1
public class Pattern1 {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}

//pattern 1.2
public class Pattern1 {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}


//pattern 1.3

public class Pattern1 {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(i+j+" ");
            }
            System.out.println();
        }
    }
}
 */
//pattern 1.4

public class Pattern1 {
    public static void main(String[] args) {
        int count =0;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                ++count;
                System.out.printf("%02d ",count);
            }
            System.out.println();
        }
    }
}

