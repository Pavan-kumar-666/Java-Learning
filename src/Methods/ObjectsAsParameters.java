package Methods;

public class ObjectsAsParameters {
    static void change(int x[],int index, int value){
        x[index]=value;
    }
    public static void main(String[] args){
        int A[]={2,4,6,8,10};
        change(A,2,69);
        for(int x:A){
            System.out.print(x+" ");
        }
    }
}
