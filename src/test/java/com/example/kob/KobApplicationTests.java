package com.example.kob;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.sql.*;

@SpringBootTest
class KobApplicationTests {

    @Test
    void contextLoads() {
//        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//        String password = passwordEncoder.encode("admin123456");
//        System.out.println("ccccc  "+password);

        // JDBC连接URL
        String url = "jdbc:singlestore://svc-b8d573fb-d63a-4f3e-8cad-ea253c748b72-dml.aws-oregon-4.svc.singlestore.com:3306/openaidatabase";
        String username = "admin";
        String password = "HaHa123456";
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement stmt = connection.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT NOW()");
            rs.next();
            System.out.println(rs.getTimestamp(1));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
