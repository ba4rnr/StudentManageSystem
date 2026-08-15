package lzw.main;

import lzw.data.Repository;
import lzw.entity.Student;
import lzw.entity.UserType;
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
                    System.out.println(menu.getExitMessage());
                    return;
                case 1:
                    login(sc, menu, userService, adminService);
                    break;
                default:
                    System.out.println(menu.getInputErrorMessage());
                    break;
            }
        }
    }

    private static void login(Scanner sc, Menu menu, UserService userService, AdminService adminService) {
        System.out.print(menu.getUsernamePrompt());
        String username = sc.next();
        System.out.print(menu.getPasswordPrompt());
        String password = sc.next();

        UserType userType = userService.login(username, password);

        switch (userType) {
            case ADMIN:
                showAdminMenu(sc, menu, adminService);
                break;
            case TEACHER:
                showRoleMenu(sc, menu.getTeacherPage(), menu);
                break;
            case STUDENT:
                showRoleMenu(sc, menu.getStudentPage(), menu);
                break;
            default:
                System.out.println(menu.getLoginFailedMessage());
                break;
        }
    }

    private static void showAdminMenu(Scanner sc, Menu menu, AdminService adminService) {
        while (true) {
            System.out.print(menu.getAdminPage());
            int choice = sc.nextInt();
            switch (choice) {
                case 0:
                    System.out.println("已退出登录");
                    return;
                case 3:
                    addStudent(sc, menu, adminService);
                    break;
                default:
                    System.out.println(menu.getInputErrorMessage());
                    break;
            }
        }
    }

    private static void addStudent(Scanner sc, Menu menu, AdminService adminService) {
        System.out.println(menu.getAddStudentPage());
        System.out.print(menu.getUsernamePrompt());
        String username = sc.next();
        System.out.print(menu.getPasswordPrompt());
        String password = sc.next();
        System.out.print("请输入学号: ");
        String id = sc.next();
        System.out.print("请输入姓名: ");
        String name = sc.next();
        System.out.print("请输入年龄: ");
        int age = sc.nextInt();
        System.out.print("请输入性别: ");
        String gender = sc.next();
        System.out.print("请输入专业: ");
        String major = sc.next();

        Student student = new Student(username, password, id, name, age, gender, major);
        adminService.addStudent(student);
        System.out.println(menu.getAddStudentSuccessMessage());
    }

    private static void showRoleMenu(Scanner sc, String page, Menu menu) {
        while (true) {
            System.out.print(page);
            int choice = sc.nextInt();
            if (choice == 0) {
                System.out.println("已退出登录");
                return;
            }
            System.out.println(menu.getInputErrorMessage());
        }
    }
}
