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



}
