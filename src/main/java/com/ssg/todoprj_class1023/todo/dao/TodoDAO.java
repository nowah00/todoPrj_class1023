package com.ssg.todoprj_class1023.todo.dao;

import lombok.Cleanup;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
// Connection 부분은 꼭 단위테스트 진행해야한다.
public class TodoDAO {

    public String getTime() {
        String now = null;

        try (Connection connection = ConnectionUtil.INSTANCE.getConnection();
             PreparedStatement pStmt = connection.prepareStatement("SELECT now()");
             ResultSet rs = pStmt.executeQuery()) {
            rs.next();
            now = rs.getString(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return now;
    }

    // 최소한의 코드로 자동 close 를 해주지만 종속적이기에 최근에 잘 쓰이지는 않는다.
    public String getTime2() throws Exception {
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement pStmt = connection.prepareStatement("SELECT now()");
        @Cleanup ResultSet rs = pStmt.executeQuery();
        rs.next();
        String now = rs.getString(1);
        return now;
    }

}
