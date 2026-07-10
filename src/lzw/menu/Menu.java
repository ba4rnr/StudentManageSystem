package lzw.menu;

public class Menu {
    private final String greetPage= """
            欢迎使用学生管理系统！
            1：登录
            0：退出
            """;

    private final String passwordPage1="请输入用户名：";
    private final String passwordPage2="请输入密码：";

    private final String adminPage= """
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

    public String getPasswordPage(int i){
        if(i==1){
            return passwordPage1;
        }else if (i==2){
            return passwordPage2;
        }else {
            return "";
        }
    }

}
