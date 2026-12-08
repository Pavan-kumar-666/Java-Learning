package OOPs;

import java.util.*;
class circle{
    public double radius;
    public double area(){
        return Math.PI * Math.pow(radius, 2);
    }
    public double perimeter(){
        return 2*Math.PI*radius;
    }
    public double circumference(){
        return perimeter();
    }
}
public class ClassExercise {
    public static void main(String[] args){
        circle c1=new circle();
        circle c2=new circle();

        c1.radius=7;
        c2.radius=14;

        System.out.println("area1 :"+c1.area());
        System.out.println("perimeter1 :"+c1.perimeter());
        System.out.println("circumference1 :"+c1.circumference());

        System.out.println("area2 :"+c2.area());
        System.out.println("perimeter2 :"+c2.perimeter());
        System.out.println("circumference2 :"+c2.circumference());
    }
}
