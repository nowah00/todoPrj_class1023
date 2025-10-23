package com.ssg.todoprj_class1023.todo.dao;

import com.ssg.todoprj_class1023.todo.domain.TodoVO;
import lombok.Cleanup;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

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

    public List<TodoVO> selectAll() throws Exception {
        String sql = "SELECT * FROM todo";
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement pStmt = connection.prepareStatement(sql);
        @Cleanup ResultSet rs = pStmt.executeQuery();
        List<TodoVO> list = new ArrayList<>();
        while (rs.next()) {
            TodoVO vo = TodoVO.builder()
                    .tno(rs.getInt("tno"))
                    .title(rs.getString("title"))
                    .dueDate(rs.getDate("dueDate").toLocalDate())
                    .finished(rs.getBoolean("finished"))
                    .build();
            list.add(vo);
        }
        return list;
    }

    public TodoVO selectOne(Long tno) throws Exception {
        String sql = "SELECT * FROM todo WHERE tno = ?";
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement pStmt = connection.prepareStatement(sql);
        pStmt.setLong(1, tno);
        @Cleanup ResultSet rs = pStmt.executeQuery();
        rs.next();
        TodoVO vo = TodoVO.builder()
                .tno(rs.getLong("tno"))
                .title(rs.getString("title"))
                .dueDate(rs.getDate("dueDate").toLocalDate())
                .finished(rs.getBoolean("finished"))
                .build();
        return vo;
    }

    public void insert(TodoVO vo) throws Exception {
        String sql = "INSERT INTO todo(title,dueDate,finished) VALUES(?,?,?)";
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement pStmt = connection.prepareStatement(sql);
        pStmt.setString(1, vo.getTitle());
        pStmt.setDate(2, Date.valueOf(vo.getDueDate()));
        pStmt.setBoolean(3, vo.isFinished());
        pStmt.executeUpdate();
    }

    public void update(TodoVO vo) throws Exception {
        String sql = "UPDATE todo SET title = ?, finished = ? WHERE tno = ?";
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement pStmt = connection.prepareStatement(sql);
        pStmt.setString(1, vo.getTitle());
        pStmt.setBoolean(2, vo.isFinished());
        pStmt.setLong(3, vo.getTno());
        pStmt.executeUpdate();
    }

    public void delete(Long tno) throws Exception {
        String sql = "DELETE FROM todo WHERE tno = ?";
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement pStmt = connection.prepareStatement(sql);
        pStmt.setLong(1, tno);
        pStmt.executeUpdate();
    }

}