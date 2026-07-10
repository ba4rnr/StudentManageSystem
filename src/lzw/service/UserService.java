package lzw.service;

import lzw.data.Repository;
import lzw.entity.*;

public class UserService {

    private final Repository repository;

    public UserService(Repository repository) {
        this.repository = repository;
    }

    public UserType login(String username, String password){
        for (int i = 0; i < repository.getAdminSize(); i++) {
            if (isSameUser(username, password, repository.getAdmin(i))) {
                return UserType.ADMIN;
            }
        }
       for (int i = 0; i < repository.getTeacherSize(); i++) {
            if (isSameUser(username, password, repository.getTeacher(i))) {
                return UserType.TEACHER;
            }
       }
       for (int i = 0; i < repository.getStudentSize(); i++) {
           if (isSameUser(username, password, repository.getStudent(i))) {
               return UserType.STUDENT;
           }
       }
        return UserType.UNKNOWN;
    }

    private boolean isSameUser(String username, String password, User user) {
        return username.equals(user.getUsername()) && password.equals(user.getPassword());
    }
}
