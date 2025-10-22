package com.example.clashawareplanner.controller;

import com.example.clashawareplanner.model.ClassSchedule;
import com.example.clashawareplanner.model.Conflict;
import com.example.clashawareplanner.service.ClassScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * ClassScheduleController - REST API Controller for ClassSchedule operations
 * 
 * This class demonstrates several Java concepts:
 * - REST API design with @RestController
 * - HTTP method mapping (@GetMapping, @PostMapping, @PutMapping, @DeleteMapping)
 * - Request parameter handling (@PathVariable, @RequestBody)
 * - Response entity handling with ResponseEntity
 * - Exception handling with @ExceptionHandler
 * - Cross-origin resource sharing with @CrossOrigin
 * - Dependency injection with @Autowired
 */
@RestController
@RequestMapping("/api/classes")
@CrossOrigin(origins = "*") // Allow CORS for frontend integration
public class ClassScheduleController {

    /**
     * Service dependency - demonstrates dependency injection
     */
    @Autowired
    private ClassScheduleService classScheduleService;

    /**
     * Get all class schedules - demonstrates GET mapping
     * 
     * @return ResponseEntity containing list of all class schedules
     */
    @GetMapping
    public ResponseEntity<List<ClassSchedule>> getAllClassSchedules() {
        try {
            List<ClassSchedule> classes = classScheduleService.getAllClassSchedules();
            return ResponseEntity.ok(classes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get class schedule by ID - demonstrates path variable handling
     * 
     * @param id the class schedule ID
     * @return ResponseEntity containing the class schedule if found
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClassSchedule> getClassScheduleById(@PathVariable Long id) {
        try {
            Optional<ClassSchedule> classSchedule = classScheduleService.getClassScheduleById(id);
            return classSchedule.map(ResponseEntity::ok)
                               .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Create new class schedule - demonstrates POST mapping and request body handling
     * 
     * @param classSchedule the class schedule to create
     * @return ResponseEntity containing the created class schedule
     */
    @PostMapping
    public ResponseEntity<?> createClassSchedule(@RequestBody ClassSchedule classSchedule) {
        try {
            ClassSchedule savedClass = classScheduleService.saveClassSchedule(classSchedule);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedClass);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                               .body(new ErrorResponse("Internal server error"));
        }
    }

    /**
     * Update class schedule - demonstrates PUT mapping
     * 
     * @param id the class schedule ID
     * @param classSchedule the updated class schedule
     * @return ResponseEntity containing the updated class schedule
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateClassSchedule(@PathVariable Long id, 
                                               @RequestBody ClassSchedule classSchedule) {
        try {
            ClassSchedule updatedClass = classScheduleService.updateClassSchedule(id, classSchedule);
            return ResponseEntity.ok(updatedClass);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                               .body(new ErrorResponse("Internal server error"));
        }
    }

    /**
     * Delete class schedule - demonstrates DELETE mapping
     * 
     * @param id the class schedule ID
     * @return ResponseEntity indicating success or failure
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClassSchedule(@PathVariable Long id) {
        try {
            classScheduleService.deleteClassSchedule(id);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                               .body(new ErrorResponse("Internal server error"));
        }
    }

    /**
     * Get classes by day - demonstrates query parameter handling
     * 
     * @param day the day of the week
     * @return ResponseEntity containing list of classes for the specified day
     */
    @GetMapping("/day/{day}")
    public ResponseEntity<List<ClassSchedule>> getClassesByDay(@PathVariable Integer day) {
        try {
            List<ClassSchedule> classes = classScheduleService.getClassesByDay(day);
            return ResponseEntity.ok(classes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get all conflicts - demonstrates business logic exposure
     * 
     * @return ResponseEntity containing list of all conflicts
     */
    @GetMapping("/conflicts")
    public ResponseEntity<List<Conflict>> getAllConflicts() {
        try {
            List<Conflict> conflicts = classScheduleService.getAllConflicts();
            return ResponseEntity.ok(conflicts);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get statistics - demonstrates data aggregation
     * 
     * @return ResponseEntity containing statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<ClassScheduleService.ClassScheduleStatistics> getStatistics() {
        try {
            ClassScheduleService.ClassScheduleStatistics stats = classScheduleService.getStatistics();
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Check for conflicts with a new class - demonstrates validation endpoint
     * 
     * @param classSchedule the class schedule to check
     * @return ResponseEntity containing conflict information
     */
    @PostMapping("/check-conflicts")
    public ResponseEntity<?> checkConflicts(@RequestBody ClassSchedule classSchedule) {
        try {
            List<ClassSchedule> conflicts = classScheduleService.findConflictingClasses(classSchedule);
            return ResponseEntity.ok(conflicts);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                               .body(new ErrorResponse("Internal server error"));
        }
    }

    /**
     * Error response class - demonstrates inner classes
     */
    public static class ErrorResponse {
        private final String message;
        private final long timestamp;

        public ErrorResponse(String message) {
            this.message = message;
            this.timestamp = System.currentTimeMillis();
        }

        public String getMessage() {
            return message;
        }

        public long getTimestamp() {
            return timestamp;
        }
    }
}

