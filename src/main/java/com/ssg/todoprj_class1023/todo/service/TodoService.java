package com.ssg.todoprj_class1023.todo.service;

import com.ssg.todoprj_class1023.todo.dto.TodoDTO;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// ENUM 타입으로 작성시 장단점
//      장점: 정해진 수만큼 객체를 생성할 수 있다.
//      단점: 상속 불가, 유연성 떨어짐
public enum TodoService {
    // 객체의 개수를 정할때 사용한다.
    // 현재는 1개이므로 컨트롤러에 서비스 객체 1개만 사용 => TodoService.INSTENCE 접근
    // 객체를 하나만 생성해서 사용 싱글톤 패턴(singleton pattern)
    // 이렇게 설계한 이유: 여러 컨트롤러들이 TodoService 객체를 통해서 원하는 데이터를 주고받는 구조로 구성
    // 싱글톤 패턴: INSTANCE 로 단일 객체 생성
    INSTANCE;

    public void register(TodoDTO todoDTO) {
        System.out.println("DEBUG..." + todoDTO);
    }

    public List<TodoDTO> getList() {
        List<TodoDTO> todoDTOS = IntStream.range(0, 10)
                .mapToObj(i -> {
                    TodoDTO dto = new TodoDTO();
                    dto.setTno((long) i);
                    dto.setTitle("Todo..Title" + i);
                    dto.setDueDate(LocalDate.now());
                    return dto;
                })
                .collect(Collectors.toList());
        return todoDTOS;
    }

    public TodoDTO get(Long tno) {
        TodoDTO dto = new TodoDTO();
        dto.setTno(tno);
        dto.setTitle("Sample Todo");
        dto.setDueDate(LocalDate.now());
        dto.setFinished(true);
        return dto;
    }
}