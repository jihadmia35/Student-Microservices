package bd.edu.seu.studnetmicroseivice;

import bd.edu.seu.studnetmicroseivice.models.Student;
import bd.edu.seu.studnetmicroseivice.repositories.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StudentTest {

    @Autowired
    StudentRepository studentRepository;

    @Test
    void saveST(){
        Student student = new Student();
        student.setName("Samir");
        student.setCgpa(3.50);

        studentRepository.save(student);
    }

}
