package Revision;

import java.util.Arrays;
import java.util.Scanner;

public class TR51 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=6;
        int A[]={1,2,3,6,5,4};
        int B[]={1,2,3,4,5,6};
        Arrays.sort(A);
        System.out.println(Arrays.binarySearch(A,4));

    }

}

