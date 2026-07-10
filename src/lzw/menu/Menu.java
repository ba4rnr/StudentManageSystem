package lzw.menu;

public class Menu {
    private String greetPage= """
            欢迎使用学生管理系统！
            请输入用户名：
            """;
    private String passwordPage="请输入密码：";

    private String adminPage= """
            欢迎，管理员！
            请选择操作：
            1：查找学生
            2：查找老师
            3：添加学生
            4：添加老师
            0：退出
            请输入你的操作：
            """;

    public String getGreetPage() {
        return greetPage;
    }
}
