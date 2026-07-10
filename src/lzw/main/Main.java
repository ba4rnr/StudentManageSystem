package lzw.main;

import lzw.data.Repository;
import lzw.menu.Menu;
import lzw.service.AdminService;
import lzw.service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Repository repository=new Repository();
        Menu menu=new Menu();
        UserService userService=new UserService(repository);
        AdminService adminService=new AdminService(repository);
        Scanner sc=new Scanner(System.in);
        while (true){
            System.out.print(menu.getGreetPage());
            int choice=sc.nextInt();
            switch (choice){
                case 0:
                    System.out.println("您已退出");
                    return;
                case 1:
                    break;
                default:
                    System.out.println("输入有误，请重新输入");
                    break;
            }
        }
    }
}
