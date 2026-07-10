package lzw.service;

import lzw.data.Repository;
import lzw.entity.User;

public class StudentService {

    Repository repository=new Repository();

    String login(User user){
        String n=user.getUsername();
        String p=user.getPassword();
        for (int i = 0; i < repository.getAdminSize(); i++) {
            if (n==repository.getAdmin(i).getUsername()){
                if(p==repository.getAdmin(i).getPassword()){
                    return "Admin";
                }
            }
        }
       for (int i = 0; i < repository.getTeacherSize(); i++) {
            if (n==repository.getTeacher(i).getUsername()){
                if(p==repository.getTeacher(i).getPassword()){
                    return "Teacher";
                }
            }
       }
       for (int i = 0; i < repository.getStudentSize(); i++) {
           if (n == repository.getStudent(i).getUsername()) {
               if (p == repository.getStudent(i).getPassword()) {
                   return "Student";
               }
           }
       }
        return "null";
    }

}
