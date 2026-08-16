package lzw.service;

import lzw.data.Repository;
import lzw.entity.*;

public class UserService {

    private final Repository repository;

    public UserService(Repository repository) {
        this.repository = repository;
    }

    public UserType login(String username, String password){
        return this.repository.login(username,password);
    }

}
