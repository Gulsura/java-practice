public class Student {

    private String name;
    private int age;
    private int grade;

    public Student(String name, int age, int grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getGrade() {
        return grade;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Invalid value!");
        } else {
            this.age = age;
        }
    }

    public void setGrade(int grade) {
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid value!");
        } else {
            this.grade = grade;
        }
    }
}