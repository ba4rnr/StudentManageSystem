package lzw.main;

import lzw.util.DBUtil;

import java.sql.Connection;
import java.sql.SQLException;

public class TestMySQL {
    public static void main(String[] args) {
        try (Connection connection = DBUtil.getConnection()) {
            System.out.println("MySQL 连接成功！");
        } catch (SQLException exception) {
            System.out.println("MySQL 连接失败：" + exception.getMessage());
        }
    }
}
