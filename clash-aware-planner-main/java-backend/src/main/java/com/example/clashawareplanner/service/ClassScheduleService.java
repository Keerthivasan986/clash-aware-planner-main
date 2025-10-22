package com.example.clashawareplanner.service;

import com.example.clashawareplanner.model.ClassSchedule;
import com.example.clashawareplanner.model.Conflict;
import com.example.clashawareplanner.repository.ClassScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * ClassScheduleService - Business Logic Layer for ClassSchedule operations
 * 
 * This class demonstrates several Java concepts:
 * - Service layer pattern
 * - Dependency injection with @Autowired
 * - Transaction management with @Transactional
 * - Exception handling with try-catch blocks
 * - Java Collections (List, ArrayList)
 * - Optional class for null safety
 * - Method overloading
 * - Static methods and utility functions
 */
@Service
@Transactional
public class ClassScheduleService {

    /**
     * Repository dependency - demonstrates dependency injection
     */
    @Autowired
    private ClassScheduleRepository classScheduleRepository;

    /**
     * Get all class schedules - demonstrates basic CRUD operations
     * 
     * @return list of all class schedules
     */
    public List<ClassSchedule> getAllClassSchedules() {
        return classScheduleRepository.findAll();
    }

    /**
     * Get class schedule by ID - demonstrates Optional usage
     * 
     * @param id the class schedule ID
     * @return Optional containing the class schedule if found
     */
    public Optional<ClassSchedule> getClassScheduleById(Long id) {
        return classScheduleRepository.findById(id);
    }

    /**
     * Save class schedule - demonstrates transaction management
     * 
     * @param classSchedule the class schedule to save
     * @return the saved class schedule
     */
    public ClassSchedule saveClassSchedule(ClassSchedule classSchedule) {
        // Validate the class schedule before saving
        validateClassSchedule(classSchedule);
        
        // Check for conflicts before saving
        List<ClassSchedule> conflicts = findConflictingClasses(classSchedule);
        if (!conflicts.isEmpty()) {
            throw new IllegalArgumentException("Class schedule conflicts with existing classes");
        }
        
        return classScheduleRepository.save(classSchedule);
    }

    /**
     * Update class schedule - demonstrates update operations
     * 
     * @param id the class schedule ID
     * @param classSchedule the updated class schedule
     * @return the updated class schedule
     */
    public ClassSchedule updateClassSchedule(Long id, ClassSchedule classSchedule) {
        Optional<ClassSchedule> existingSchedule = classScheduleRepository.findById(id);
        
        if (existingSchedule.isPresent()) {
            ClassSchedule existing = existingSchedule.get();
            existing.setSubject(classSchedule.getSubject());
            existing.setDayOfWeek(classSchedule.getDayOfWeek());
            existing.setStartTime(classSchedule.getStartTime());
            existing.setEndTime(classSchedule.getEndTime());
            existing.setInstructor(classSchedule.getInstructor());
            existing.setRoom(classSchedule.getRoom());
            
            validateClassSchedule(existing);
            return classScheduleRepository.save(existing);
        } else {
            throw new IllegalArgumentException("Class schedule not found with id: " + id);
        }
    }

    /**
     * Delete class schedule - demonstrates delete operations
     * 
     * @param id the class schedule ID
     */
    public void deleteClassSchedule(Long id) {
        if (classScheduleRepository.existsById(id)) {
            classScheduleRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Class schedule not found with id: " + id);
        }
    }

    /**
     * Get classes by day - demonstrates query methods
     * 
     * @param dayOfWeek the day of the week
     * @return list of classes for the specified day
     */
    public List<ClassSchedule> getClassesByDay(Integer dayOfWeek) {
        return classScheduleRepository.findByDayOfWeek(dayOfWeek);
    }

    /**
     * Find conflicting classes - demonstrates business logic
     * 
     * @param classSchedule the class schedule to check
     * @return list of conflicting classes
     */
    public List<ClassSchedule> findConflictingClasses(ClassSchedule classSchedule) {
        return classScheduleRepository.findConflictingClasses(
            classSchedule.getDayOfWeek(),
            classSchedule.getStartTime(),
            classSchedule.getEndTime()
        );
    }

    /**
     * Get all conflicts - demonstrates complex business logic
     * 
     * @return list of all conflicts
     */
    public List<Conflict> getAllConflicts() {
        List<Conflict> conflicts = new ArrayList<>();
        List<ClassSchedule> allClasses = getAllClassSchedules();
        
        // Check for conflicts between all classes
        for (int i = 0; i < allClasses.size(); i++) {
            for (int j = i + 1; j < allClasses.size(); j++) {
                ClassSchedule class1 = allClasses.get(i);
                ClassSchedule class2 = allClasses.get(j);
                
                if (hasTimeConflict(class1, class2)) {
                    conflicts.add(new Conflict(class1, class2, ConflictType.TIME_OVERLAP));
                }
            }
        }
        
        return conflicts;
    }

    /**
     * Check if two classes have time conflict - demonstrates utility method
     * 
     * @param class1 the first class
     * @param class2 the second class
     * @return true if there is a time conflict
     */
    private boolean hasTimeConflict(ClassSchedule class1, ClassSchedule class2) {
        if (!class1.getDayOfWeek().equals(class2.getDayOfWeek())) {
            return false;
        }
        
        LocalTime start1 = class1.getStartTime();
        LocalTime end1 = class1.getEndTime();
        LocalTime start2 = class2.getStartTime();
        LocalTime end2 = class2.getEndTime();
        
        return start1.isBefore(end2) && start2.isBefore(end1);
    }

    /**
     * Validate class schedule - demonstrates validation logic
     * 
     * @param classSchedule the class schedule to validate
     * @throws IllegalArgumentException if validation fails
     */
    private void validateClassSchedule(ClassSchedule classSchedule) {
        if (classSchedule.getSubject() == null || classSchedule.getSubject().trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be null or empty");
        }
        
        if (classSchedule.getDayOfWeek() == null || classSchedule.getDayOfWeek() < 0 || classSchedule.getDayOfWeek() > 6) {
            throw new IllegalArgumentException("Day of week must be between 0 and 6");
        }
        
        if (classSchedule.getStartTime() == null || classSchedule.getEndTime() == null) {
            throw new IllegalArgumentException("Start time and end time cannot be null");
        }
        
        if (classSchedule.getStartTime().isAfter(classSchedule.getEndTime())) {
            throw new IllegalArgumentException("Start time cannot be after end time");
        }
    }

    /**
     * Get statistics - demonstrates data aggregation
     * 
     * @return statistics about the class schedules
     */
    public ClassScheduleStatistics getStatistics() {
        List<ClassSchedule> allClasses = getAllClassSchedules();
        List<Conflict> conflicts = getAllConflicts();
        
        return new ClassScheduleStatistics(
            allClasses.size(),
            conflicts.size(),
            getClassesByDay(0).size(), // Monday
            getClassesByDay(1).size(), // Tuesday
            getClassesByDay(2).size(), // Wednesday
            getClassesByDay(3).size(), // Thursday
            getClassesByDay(4).size()  // Friday
        );
    }

    /**
     * Inner class for statistics - demonstrates inner classes
     */
    public static class ClassScheduleStatistics {
        private final int totalClasses;
        private final int totalConflicts;
        private final int mondayClasses;
        private final int tuesdayClasses;
        private final int wednesdayClasses;
        private final int thursdayClasses;
        private final int fridayClasses;

        public ClassScheduleStatistics(int totalClasses, int totalConflicts,
                                     int mondayClasses, int tuesdayClasses,
                                     int wednesdayClasses, int thursdayClasses,
                                     int fridayClasses) {
            this.totalClasses = totalClasses;
            this.totalConflicts = totalConflicts;
            this.mondayClasses = mondayClasses;
            this.tuesdayClasses = tuesdayClasses;
            this.wednesdayClasses = wednesdayClasses;
            this.thursdayClasses = thursdayClasses;
            this.fridayClasses = fridayClasses;
        }

        // Getters
        public int getTotalClasses() { return totalClasses; }
        public int getTotalConflicts() { return totalConflicts; }
        public int getMondayClasses() { return mondayClasses; }
        public int getTuesdayClasses() { return tuesdayClasses; }
        public int getWednesdayClasses() { return wednesdayClasses; }
        public int getThursdayClasses() { return thursdayClasses; }
        public int getFridayClasses() { return fridayClasses; }
    }
}

