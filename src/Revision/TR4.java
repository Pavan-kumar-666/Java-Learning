package Revision;

public class TR4 {
    public static void main(String[] args){
        char [] grades={'A','C','B','X','F'};
        for(char g:grades){
            SystemCheck:
            switch(g) {
                case 'A' -> System.out.println("Distinction");
                case 'B' , 'C' -> System.out.println("Pass");
                case 'F' -> System.out.println("Fail");
                case 'X' -> {
                    System.out.println("System Error. Halting.");
                    break SystemCheck;
                }
            }
        }
    }
}
