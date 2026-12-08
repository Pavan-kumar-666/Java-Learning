package Revision;

public class TR2 {
    public static void main(String[] args){
    String str="    Pavan.kumar@Alliance.edu.in   ";
    str=str.trim().toLowerCase();
    int x=str.indexOf("@");
    String domain=str.substring(x+1);
    if(domain.equals("alliance.edu.in")) System.out.println("University Email Verified");
    else System.out.println("Invalid Domain");

}
}
