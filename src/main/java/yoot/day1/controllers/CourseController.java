package yoot.day1.controllers;

import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import yoot.day1.common.ApiResponse;
import yoot.day1.domain.entity.Course;
import yoot.day1.repository.CourseRepository;
import yoot.day1.service.CourseService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    public ResponseEntity<ApiResponse<List<Course>>> getCourses() {
        return ResponseEntity.ok(ApiResponse.success("Success", courseService.findAll()));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathParam("id") Long id) {
        Optional<Course> course = courseService.findById(id);

        if (course.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("Success", course.get()));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> save(@RequestBody Course course) {
        return ResponseEntity.ok(ApiResponse.success("Success", courseService.save(course)));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Course>> delete(@PathVariable Long id) {
        courseService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
