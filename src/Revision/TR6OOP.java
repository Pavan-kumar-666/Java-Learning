package Revision;


    class Student {
        private String name;
        private double cgpa;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getCgpa() {
            return cgpa;
        }

        public void setCgpa(double cgpa) {
            if (cgpa > 0.0 && cgpa < 10.0) this.cgpa = cgpa;
            else System.out.println("Invalid CGPA");
        }
    }
    public class TR6OOP{
        public static void main(String[] args) {
            Student s1 = new Student();
            s1.setName("Pavan");
            s1.setCgpa(11.5);
            s1.setCgpa(8.5);
            System.out.println(s1.getName());
            System.out.println(s1.getCgpa());
        }
    }

