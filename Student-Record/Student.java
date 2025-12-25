public class Student {
    private String name;
    private String nim;
    private String major;

    public Student(String name, String nim, String major) {
        this.name = name;
        this.nim = nim;
        this.major = major;
    }

    public String getName() {
        return name;
    }

    public String getNim() {
        return nim;
    }

    public String getMajor() {
        return major;
    }
}
