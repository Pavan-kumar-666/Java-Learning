package Methods;

public class VariableArguments {
    static void show(int ...A){
        for(int x:A){
            System.out.print(x+" ");
        }
    }
    static void showList(int start,String ...s){
        for(int i=0;i<s.length;i++){
            System.out.println(start+". "+s[i]);
            start++;
        }
    }
    public static void main(String[] args){
        show();
        show(10);
        show(new int[]{1,2,3,4,5,6});
        showList(6,"Vijay","Pavan","Chandu","Teja");
    }
}
