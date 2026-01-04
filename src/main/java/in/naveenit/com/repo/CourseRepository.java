package in.naveenit.com.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.naveenit.com.entity.Course;

public interface CourseRepository   extends JpaRepository<Course, Integer> {


}
