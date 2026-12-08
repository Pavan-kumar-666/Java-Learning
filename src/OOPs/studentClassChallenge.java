package OOPs;
class Student{
    public int rollno;
    public String name;
    public String Course;
    public int m1,m2,m3;

    public int total(){
        return m1+m2+m3;
    }
    public double average(){
        return total()/3.0;
    }
    public char grade(){
        if(total()>=90) return 'O';
        else if(total()>=80 && total()<90) return 'A';
        else if(total()>=70 && total()<80) return 'B';
        else if(total()>=60 && total()<70) return 'C';
        else if(total()>=60 && total()<50) return 'D';
        else return 'F';
    }
}
public class studentClassChallenge {
    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student();
        Student s3=new Student();

        s1.m1=50;
        s1.m2=50;
        s1.m3=50;
        s2.m1=10;
        s2.m2=10;
        s2.m3=10;
        s3.m1=50;
        s3.m2=10;
        s3.m3=10;

        System.out.println(s1.total());
        System.out.println(s2.total());
        System.out.println(s3.total());
        System.out.println(s1.average());
        System.out.println(s2.average());
        System.out.println(s3.average());
        System.out.println(s1.grade());
        System.out.println(s2.grade());
        System.out.println(s3.grade());
    }
}
//Efficient one
/*
package OOPs;

class Student {
    public int rollno;
    public String name;
    public String course;
    public int m1, m2, m3;

    public int total() {
        return m1 + m2 + m3;
    }

    public double average() {
        return total() / 3.0;
    }

    public char grade() {
        int t = total();
        if (t >= 90) return 'O';
        else if (t >= 80) return 'A';
        else if (t >= 70) return 'B';
        else if (t >= 60) return 'C';
        else return 'F';
    }
}

public class StudentClassChallenge {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.m1 = 50; s1.m2 = 50; s1.m3 = 50;
        s2.m1 = 10; s2.m2 = 10; s2.m3 = 10;
        s3.m1 = 50; s3.m2 = 10; s3.m3 = 10;

        System.out.println(s1.total());
        System.out.println(s2.total());
        System.out.println(s3.total());

        System.out.println(s1.average());
        System.out.println(s2.average());
        System.out.println(s3.average());

        System.out.println(s1.grade());
        System.out.println(s2.grade());
        System.out.println(s3.grade());
    }
}

 */