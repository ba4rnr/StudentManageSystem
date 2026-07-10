package lzw.service;

import lzw.data.Repository;
import lzw.entity.*;

public class StudentService {

    Repository repository=new Repository();

    public UserType login(User user){
        String n=user.getUsername();
        String p=user.getPassword();
        for (int i = 0; i < repository.getAdminSize(); i++) {
            if (n.equals(repository.getAdmin(i).getUsername())){
                if(p.equals(repository.getAdmin(i).getPassword())){
                    return UserType.ADMIN;
                }
            }
        }
       for (int i = 0; i < repository.getTeacherSize(); i++) {
            if (n.equals(repository.getTeacher(i).getUsername())){
                if(p.equals(repository.getTeacher(i).getPassword())){
                    return UserType.TEACHER;
                }
            }
       }
       for (int i = 0; i < repository.getStudentSize(); i++) {
           if (n.equals(repository.getStudent(i).getUsername())) {
               if (p.equals(repository.getStudent(i).getPassword())) {
                   return UserType.STUDENT;
               }
           }
       }
        return UserType.NULL;
    }

    public void addStudent(Student student){repository.addStudent(student);}
    public void addTeacher(Teacher teacher){repository.addTeacher(teacher);}
    public void addAdmin(Admin admin){repository.addAdmin(admin);}



}
