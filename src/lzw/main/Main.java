package lzw.main;

import lzw.data.Repository;
import lzw.entity.UserType;
import lzw.menu.Menu;
import lzw.service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Repository repository=new Repository();
        Menu menu=new Menu();
        UserService userService=new UserService(repository);
        Scanner sc=new Scanner(System.in);
        while (true){
            System.out.print(menu.getGreetPage());
            int choice=sc.nextInt();
            switch (choice){
                case 0:
                    System.out.println(menu.getExitMessage());
                    return;
                case 1:
                    login(sc, menu, userService);
                    break;
                default:
                    System.out.println(menu.getInputErrorMessage());
                    break;
            }
        }
    }

    private static void login(Scanner sc, Menu menu, UserService userService) {
        System.out.print(menu.getUsernamePrompt());
        String username = sc.next();
        System.out.print(menu.getPasswordPrompt());
        String password = sc.next();

        UserType userType = userService.login(username, password);

        switch (userType) {
            case ADMIN:
                showRoleMenu(sc, menu.getAdminPage(), menu);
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
