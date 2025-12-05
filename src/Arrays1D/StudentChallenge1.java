package Arrays1D;

public class StudentChallenge1 {
    //public static void main(String[] args){
    //     int A[]={1,3,4,5,7,9,2,5,6};
    //     int sum=0;
    //     for(int i=0;i<A.length;i++){
    //         sum=sum+A[i];
    //     }
    //     System.out.println(sum);
    // }
    //
    //
    // public static void main(String[] args) {
    // Scanner sc=new Scanner(System.in);
    //     int A[]={1,3,4,5,7,9,2,6};
    //     int val=sc.nextInt();
    //     for(int i=0;i<A.length;i++){
    //         if(A[i]==val) {
    //             System.out.print("Found at index " + i);
    //             System.exit(0);
    //         }
    //     }System.out.println("Not found");
    // }
    //
    // public static void main(String[] args){
    //     int A[]={1,2,3,4,5,69,7,8,9};
    //     int MAX_VALUE=0;
    //     for(int i=0;i<A.length;i++){
    //         if(A[i]>MAX_VALUE){
    //             MAX_VALUE=A[i];
    //         }
    //     }System.out.println(MAX_VALUE);
    // }

    public static void main(String[] args) {
        int A[] = {3, 9, 7, 8, 12, 6, 15, 5, 4, 10};
        int max1 = A[0];
        int max2 = A[0];
        for (int i = 0; i < A.length; i++) {
            if (A[i] > max1) {
                max2 = max1;
                max1 = A[i];
            } else if (A[i] > max2) {
                max2 = A[i];
            }
        }
        System.out.println("First Largest number: " + max1);
        System.out.println("Second Largest number: " + max2);
    }
}





