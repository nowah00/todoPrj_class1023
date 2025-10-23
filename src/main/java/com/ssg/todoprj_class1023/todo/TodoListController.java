package com.ssg.todoprj_class1023.todo;

import com.ssg.todoprj_class1023.todo.dto.TodoDTO;
import com.ssg.todoprj_class1023.todo.service.TodoService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "todoListController", urlPatterns = "/todo/list")
public class TodoListController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("/todo/list doGet() 호출");
        List<TodoDTO> todoDTOList = TodoService.INSTANCE.getList();

        req.setAttribute("list", todoDTOList);

//        "/WEB-INF/todo/list.jsp" 여기로 req,resp 를 가지고 가겠다
        req.getRequestDispatcher("/WEB-INF/todo/list.jsp").forward(req,resp);

    }
}
