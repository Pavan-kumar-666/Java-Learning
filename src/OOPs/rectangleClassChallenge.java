package OOPs;
class Rectangle{
    public int length;
    public int breadth;

    public int area(){
        return length*breadth;
    }
    public int perimeter(){
        return 2*(length+breadth);
    }
    public boolean isSquare(){
        return length==breadth;
    }
}
public class rectangleClassChallenge {
    public static void main(String[] args) {
        Rectangle r1=new Rectangle();
        Rectangle r2=new Rectangle();

        r1.length=10;
        r1.breadth=20;
        r2.length=10;
        r2.breadth=10;

        System.out.println("Area of rectangle1 is: "+r1.area());
        System.out.println("Perimeter of rectangle1 is: "+r1.perimeter());
        System.out.println("Does rectangle1 is square :"+r1.isSquare());
        System.out.println("Area of rectangle2 is: "+r2.area());
        System.out.println("Perimeter of rectangle2 is: "+r2.perimeter());
        System.out.println("Does rectangle2 is square :"+r2.isSquare());


    }
}
