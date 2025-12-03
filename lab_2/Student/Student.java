public class Student {

    private String name;
    private int age;
    private String track;


    public Student(String name, int age, String track) {
        this.name = name;
        this.age = age;
        this.track = track;
    }
    public Student() {
        this.name = "";
        this.age = -1;
        this.track = "";
    }
    public void print() {
        System.out.println("name  > " + name);
        System.out.println("age   > " + age);
        System.out.println("track > " + track);
        System.out.println("************************");
    }
}
