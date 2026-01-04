package in.naveenit.com.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.naveenit.com.entity.Course;
import in.naveenit.com.repo.CourseRepository;

@RestController
public class CourseController {
	
	
	 private CourseRepository repository;
	 // CREATE
    @PostMapping("/add")
    public Course create(@RequestBody Course course) {
        return repository.save(course);
    }

    // GET ALL
    @GetMapping
    public List<Course> getAll() {
        return repository.findAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Course getById(@PathVariable Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public Course update(@PathVariable Integer id,
                         @RequestBody Course course) {
        course.setId(id);
        return repository.save(course);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        repository.deleteById(id);
    }
	

}
