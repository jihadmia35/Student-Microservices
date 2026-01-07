package bd.edu.seu.studnetmicroseivice.repositories;

import bd.edu.seu.studnetmicroseivice.models.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student, String> {
}
