package lzw.data;

import lzw.entity.Admin;
import lzw.entity.Student;
import lzw.entity.Teacher;

import java.util.ArrayList;

public class Repository {
    private ArrayList<Student> students=new ArrayList<>();
    private ArrayList<Teacher> teachers=new ArrayList<>();
    private ArrayList<Admin> admins=new ArrayList<>();

    public Repository(){
        this.admins.add(new Admin("admin", "123456", lzw.entity.UserType.ADMIN));
    }

    public Student getStudent(int i){
        return this.students.get(i);
    }

    public void addStudent(Student student){this.students.add(student);}

    public int getStudentSize(){
        return this.students.size();
    }

    public Teacher getTeacher(int i){
        return this.teachers.get(i);
    }

    public void addTeacher(Teacher teacher){this.teachers.add(teacher);}

    public int getTeacherSize(){
        return this.teachers.size();
    }

    public void addAdmin(Admin admin){this.admins.add(admin);}

    public Admin getAdmin(int i){
        return this.admins.get(i);
    }

    public int getAdminSize(){return this.admins.size();}
}
