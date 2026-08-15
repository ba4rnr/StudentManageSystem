package lzw.menu;

public class Menu {
    private final String greetPage = """
            欢迎使用学生管理系统
            1: 登录
            0: 退出
            请输入你的选择:
            """;

    private final String usernamePrompt = "请输入用户名: ";
    private final String passwordPrompt = "请输入密码: ";

    private final String adminPage = """
            欢迎，管理员
            请选择操作:
            1: 查找学生
            2: 查找老师
            3: 添加学生
            4: 添加老师
            5: 添加管理员
            0: 退出登录
            请输入你的选择:
            """;

    private final String teacherPage = """
            欢迎，老师
            请选择操作:
            1: 查看学生
            0: 退出登录
            请输入你的选择:
            """;

    private final String studentPage = """
            欢迎，学生
            请选择操作:
            1: 查看个人信息
            0: 退出登录
            请输入你的选择:
            """;

    private final String addStudentPage = """
            添加学生
            请依次输入学生的用户名、密码、学号、姓名、年龄、性别、专业
            """;

    private final String addTeacherPage = """
            添加老师
            请依次输入老师的用户名、密码
            """;

    private final String addAdminPage = """
            添加管理员
            请依次输入管理员的用户名、密码
            """;

    private final String inputErrorMessage = "输入有误，请重新输入";
    private final String exitMessage = "您已退出";
    private final String loginFailedMessage = "用户名或密码错误，请重新输入";
    private final String addStudentSuccessMessage = "学生添加成功";

    public String getGreetPage() {
        return greetPage;
    }

    public String getUsernamePrompt() {
        return usernamePrompt;
    }

    public String getPasswordPrompt() {
        return passwordPrompt;
    }

    public String getAdminPage() {
        return adminPage;
    }

    public String getTeacherPage() {
        return teacherPage;
    }

    public String getStudentPage() {
        return studentPage;
    }

    public String getAddStudentPage() {
        return addStudentPage;
    }

    public String getAddTeacherPage() {
        return addTeacherPage;
    }

    public String getAddAdminPage() {
        return addAdminPage;
    }

    public String getInputErrorMessage() {
        return inputErrorMessage;
    }

    public String getExitMessage() {
        return exitMessage;
    }

    public String getLoginFailedMessage() {
        return loginFailedMessage;
    }

    public String getAddStudentSuccessMessage() {
        return addStudentSuccessMessage;
    }

    public String getPasswordPage(int i) {
        if (i == 1) {
            return usernamePrompt;
        } else if (i == 2) {
            return passwordPrompt;
        } else {
            return "";
        }
    }
}
