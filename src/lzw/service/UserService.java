package lzw.service;

import lzw.data.Repository;
import lzw.entity.*;
import lzw.menu.Menu;

import java.util.Scanner;

public class UserService {

    Repository repository=new Repository();

    Menu menu=new Menu();

    public UserService(Repository repository) {
        this.repository = repository;
    }

    public UserType login(String n,String p){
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
        return UserType.UNKNOWN;
    }


}
