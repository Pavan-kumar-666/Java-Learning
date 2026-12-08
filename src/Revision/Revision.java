package Revision;
import java.util.Scanner;

public class Revision {

//        public static void main(String[] args){
//        Scanner sc=new Scanner(System.in);
//        sc.useRadix(16);
//        int x=sc.nextInt();
//        System.out.println(x);
//        byte b1=0b1010;
//        byte b2=012;
//        byte b3=0xA;
//        byte b4=10;
//        System.out.println(b2);
//
//    }

    public static void main(String[] args) {
        int x=11;
        System.out.println(Integer.toBinaryString(x));
        System.out.println(Integer.toHexString(x));
        System.out.println(Integer.toOctalString(x));
    }
}
