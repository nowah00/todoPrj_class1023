import com.ssg.todoprj_class1023.todo.dao.TodoDAO;
import com.ssg.todoprj_class1023.todo.domain.TodoVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

public class TodoDAOTests {
    private TodoDAO todoDAO;
    // 다른 메서드들 실행 전 todoDAO 먼저 생성
    @BeforeEach
    public void ready() {
        todoDAO = new TodoDAO();
    }
    // SQL 에서 지금 시간 데이터 가져오기 테스트
    @Test
    public void testTime() throws Exception {
        System.out.println("지금 시간 : " + todoDAO.getTime());
    }
    // SQL 에서 지금 시간 데이터 가져오기 테스트2
    @Test
    public void testTime2() throws Exception {
        System.out.println("지금 시간 : " + todoDAO.getTime2());
    }
    // 리스트 전체 조회 테스트
    @Test
    public void testReadAll() throws Exception {
        List<TodoVO> list = todoDAO.selectAll();
        list.forEach(System.out::println);
    }
    // 하나만 조회 테스트
    @Test
    public void testReadOne() throws Exception {
        Long tno = 1L;
        TodoVO vo = todoDAO.selectOne(tno);
        System.out.println(vo);
    }
    // 데이터 입력 테스트
    @Test
    public void testInsert() throws Exception {
        TodoVO vo = TodoVO.builder().
                title("Sample Title toto..4")
                .dueDate(LocalDate.now())
                .build();

        todoDAO.insert(vo);
    }
    // 데이터 수정 테스트
    @Test
    public void testUpdate() throws Exception {
        TodoVO vo = TodoVO.builder().
                title("Sample Title toto??1")
                .finished(true)
                .tno(1L)
                .build();
        todoDAO.update(vo);
    }
    // 데이터 삭제 테스트
    @Test
    public void testDelete() throws Exception {
        Long tno = 1L;
        todoDAO.delete(tno);
    }
}
