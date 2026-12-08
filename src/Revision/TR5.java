package Revision;
import java.util.Arrays;
public class TR5 {
    public static void main(String[] args){
        int data[]={45,12,89,33,7};
        Arrays.sort(data);
        int a=Arrays.binarySearch(data,33);
        System.out.println(Arrays.toString(data));
        System.out.println(a);

    }
}
