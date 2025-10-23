package com.ssg.todoprj_class1023.todo.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import java.time.LocalDate;

// VO (Value Object) 읽기 전용
@Getter // 읽기
@Builder // 객체 생성시 빌더패턴을 이용하기 위해 추가
@ToString // 객체값 확인
public class TodoVO {
    private long tno;
    private String title;
    private LocalDate dueDate;
    private boolean finished;
}
