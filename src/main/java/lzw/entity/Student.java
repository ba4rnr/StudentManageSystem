package lzw.entity;

public class Student extends User {
    private String id;
    private String name;
    private int age;
    private String gender;
    private String major;

    public Student(String username, String password, UserType type) {
        super(username, password, type);
    }

    public Student(String username, String password, String id, String name, int age, String gender, String major) {
        super(username, password, UserType.STUDENT);
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.major = major;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
}
