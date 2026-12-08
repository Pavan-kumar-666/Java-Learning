package Revision;

public class TR3 {
    public static void main(String[] args){
        String regex=("[A-Z]{2}-\\d{2}-[A-Z]{3}-\\d{3}");
        String str="AU-26-CSE-254";
        if(str.matches(regex)) System.out.println("Access Granted");
        else if(!str.isEmpty()) System.out.println("Invalid Id format");
    }
}
