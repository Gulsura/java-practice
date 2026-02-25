public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Ali", 20, 85);
        Student s2 = new Student("Leyla", 19, 92);

        System.out.println("Student 1:");
        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
        System.out.println("Grade: " + s1.getGrade());

        System.out.println();

        System.out.println("Student 2:");
        System.out.println("Name: " + s2.getName());
        System.out.println("Age: " + s2.getAge());
        System.out.println("Grade: " + s2.getGrade());

        System.out.println();

        s1.setGrade(150);

        s2.setGrade(95);

        System.out.println("Updated grade of Student 2: " + s2.getGrade());
    }
}