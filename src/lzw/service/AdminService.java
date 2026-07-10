package lzw.service;

import lzw.entity.Admin;
import lzw.entity.Student;
import lzw.entity.Teacher;

public class AdminService extends UserService{
    public void addStudent(Student student){super.repository.addStudent(student);}
    public void addTeacher(Teacher teacher){super.repository.addTeacher(teacher);}
    public void addAdmin(Admin admin){super.repository.addAdmin(admin);}

}
