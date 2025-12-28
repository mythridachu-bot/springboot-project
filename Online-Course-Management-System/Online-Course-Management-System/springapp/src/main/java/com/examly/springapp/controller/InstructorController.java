package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    // CREATE Instructor
    @PostMapping
    public ResponseEntity<Instructor> createInstructor(@RequestBody Instructor instructor) {
        if (instructor == null) return ResponseEntity.badRequest().build();
        Instructor saved = instructorService.saveInstructor(instructor);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET All Instructors
    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        List<Instructor> instructors = instructorService.getAllInstructors();
        if (instructors.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(instructors);
    }

    // GET Instructor by ID
    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Long id) {
        Instructor instructor = instructorService.getInstructorById(id);
        if (instructor == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(instructor);
    }

    // UPDATE Instructor
    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(@PathVariable Long id,
                                                       @RequestBody Instructor instructor) {
        Instructor updated = instructorService.updateInstructor(id, instructor);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    // DELETE Instructor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        boolean deleted = instructorService.deleteInstructor(id);
        if (!deleted) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

   

    // GET Instructors by Specialization
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<?> getInstructorsBySpecialization(@PathVariable String specialization) {
        List<Instructor> instructors = instructorService.getInstructorsBySpecialization(specialization);
        if (instructors.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No instructors found with specialization: " + specialization);
        return ResponseEntity.ok(instructors);
    }

    @GetMapping("/page/{pageNo}/{pageSize}")
public ResponseEntity<Page<Instructor>> getInstructorsWithPagination(
        @PathVariable int pageNo,
        @PathVariable int pageSize) {

    Page<Instructor> page = instructorService.getInstructorsWithPagination(pageNo, pageSize);

    if (page.hasContent()) {
        return ResponseEntity.ok(page);
    } else {
        return ResponseEntity.noContent().build();
    }
}

}
