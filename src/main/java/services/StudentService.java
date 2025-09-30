package services;


import java.util.List;
import models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositories.StudentRepository;

@Service
public class StudentService {
    @Autowired
    StudentRepository repo;

    public Student create(Student s) {
        return repo.save(s);
    }

    
    public Student get(Integer id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public List<Student> list() {
        return repo.findAll();
    }

    public Student update(Integer id, Student s) {
        Student cur = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        cur.setName(s.getName());
        cur.setMajor(s.getMajor());
        cur.setGrade(s.getGrade());
        return repo.save(cur);
    }

    public void delete(Integer id) {
        if (!repo.existsById(id)) throw new RuntimeException("Student not found");
        repo.deleteById(id);
    }
}
