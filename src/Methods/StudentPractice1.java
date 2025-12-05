package Methods;
import java.util.Scanner;
//Prime number
public class StudentPractice1 {

    /*static boolean isPrime(int n){
        if (n<=1) return false;
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                return false;
            }
        }return true;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(isPrime(n));
    }

    //GCD
 static int gcd(int m, int n) {
     while (m != n) {
         if (m > n) {
             m = m - n;
         } else if (n > m) {
             n = n - m;
         }
     }
     return m;
 }
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    System.out.println(gcd(m,n));
     }

     */
    //max of array
static int max(int A[]) {
    int m = A[0];
    for (int i = 1; i < A.length; i++) {
        if (A[i] > m) {
            m = A[i];
        }
    }
    return m;
}
     public static void main(String[] args){
         int A[]={1,2,3,4,6,5,7,3,9,1};
         System.out.println(max(A));


     }





 }









