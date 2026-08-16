package lzw.data;

import lzw.entity.Student;
import lzw.entity.UserType;
import lzw.util.DBUtil;

import java.sql.*;

public class Repository {
    public UserType login(String username,String password){
        String sql="select role from t_user where username=? and password=?";
        try(Connection conn= DBUtil.getConnection(); PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,username);
            ps.setString(2,password);

            try(ResultSet rs=ps.executeQuery()){
                if (rs.next()){
                    return UserType.valueOf(rs.getString("role"));
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return UserType.UNKNOWN;
    }

    public boolean addStudent(Student student){
        String sql1="insert into t_user (username,password,role) values (?,?,'STUDENT')";
        try (Connection connection=DBUtil.getConnection();PreparedStatement ps1=connection.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS)){
            ps1.setString(1,student.getUsername());
            ps1.setString(2, student.getPassword());
            ps1.executeUpdate();

            int userId=0;

            try(ResultSet keys=ps1.getGeneratedKeys()){
                if (keys.next()){
                    userId=keys.getInt(1);
                }
            }

            String sql2="insert into student (id,user_id,name,age,gender,major) values (?,?,?,?,?,?)";
            try(PreparedStatement ps2=connection.prepareStatement(sql2)) {
                ps2.setString(1, student.getId());
                ps2.setInt(2, userId);
                ps2.setString(3, student.getName());
                ps2.setInt(4, student.getAge());
                ps2.setString(5, student.getGender());
                ps2.setString(6, student.getMajor());
                ps2.executeUpdate();
            }
            return true;
        }catch (SQLException e){
            e.printStackTrace();
        }

        return false;
    }

}
