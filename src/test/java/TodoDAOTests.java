import com.ssg.todoprj_class1023.todo.dao.TodoDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TodoDAOTests {
    private TodoDAO todoDAO;

    @BeforeEach
    public void ready() {
        todoDAO = new TodoDAO();
    }

    @Test
    public void testTime() throws Exception {
        System.out.println("지금 시간 : " + todoDAO.getTime());
    }

    @Test
    public void testTime2() throws Exception {
        System.out.println("지금 시간 : " + todoDAO.getTime2());
    }
}
