package bd.edu.seu.studnetmicroseivice.controller;

import bd.edu.seu.studnetmicroseivice.models.Student;
import bd.edu.seu.studnetmicroseivice.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173") // <--- Add this
public class StudentController {

    StudentRepository studentRepository;
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("api/students")
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @GetMapping("api/students/get")
    public Student findById(@RequestParam String id) {
        return studentRepository.findById(id).orElse(null);
    }

    @PostMapping("/api/students")
    public Student save(@RequestBody Student student) {
        return studentRepository.save(student);
    }

//    @PutMapping() //full object update
//    @PatchMapping() // specefic update
//    @DeleteMapping() // to delete


}
