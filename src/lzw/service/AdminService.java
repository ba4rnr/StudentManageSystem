package lzw.service;

import lzw.data.Repository;
import lzw.entity.Admin;
import lzw.entity.Student;
import lzw.entity.Teacher;

public class AdminService{

    private final Repository repository;

    public AdminService(Repository repository){
        this.repository=repository;
    }

    public void addStudent(Student student){repository.addStudent(student);}
    public void addTeacher(Teacher teacher){repository.addTeacher(teacher);}
    public void addAdmin(Admin admin){repository.addAdmin(admin);}

}
