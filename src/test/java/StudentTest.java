import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.example.demo01.Student;

public class StudentTest {

    @Test
    public void testStudentReturnsRight() {
        Student studentOne = new Student("Nguyen Khac Nhan", 20);
        Student studentTwo = new Student("Nguyen Khac Nhan", 20);
        assertTrue(studentOne.getAge() == studentTwo.getAge() &&
                studentOne.getName().equals(studentTwo.getName()));
    }

}
