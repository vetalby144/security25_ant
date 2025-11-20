package edu.pzks.security25.student;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StudentService {
    private final StudentRepository repository;

    private List<Student> students;

    @PostConstruct
    void init() {
        students.add(new Student("1","name1","description1"));
        students.add(new Student("2","name2","description2"));
        students.add(new Student("3","name3","description3"));
        repository.saveAll(students);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Student create(Student student) {
        return repository.save(student);
    }

    public Student update(Student student) {
        return repository.save(student);
    }
}

