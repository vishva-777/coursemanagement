package com.vishva007.coursemanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    @Autowired
    private InstructorRepository instructorRepository;

    @GetMapping
    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Long id) {
        Instructor instructor = instructorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        return ResponseEntity.ok(instructor);
    }

    @PostMapping
    public ResponseEntity<Instructor> createInstructor(@RequestBody Instructor instructor) {
        return ResponseEntity.ok(instructorRepository.save(instructor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(@PathVariable Long id, @RequestBody Instructor instructor) {
        Instructor existing = instructorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        existing.setName(instructor.getName());
        existing.setEmail(instructor.getEmail());
        existing.setSpecialization(instructor.getSpecialization());
        existing.setExperience(instructor.getExperience());
        return ResponseEntity.ok(instructorRepository.save(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInstructor(@PathVariable Long id) {
        instructorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
        instructorRepository.deleteById(id);
        return ResponseEntity.ok("Instructor deleted successfully!");
    }
}
