package com.example.clashawareplanner.repository;

import com.example.clashawareplanner.model.ClassSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

/**
 * ClassScheduleRepository - Data Access Layer for ClassSchedule entities
 * 
 * This interface demonstrates several Java concepts:
 * - Spring Data JPA repository pattern
 * - Interface inheritance with generics
 * - Custom query methods using @Query annotation
 * - Method naming conventions for automatic query generation
 * - Parameter binding with @Param annotation
 */
@Repository
public interface ClassScheduleRepository extends JpaRepository<ClassSchedule, Long> {

    /**
     * Find classes by day of the week - demonstrates method naming convention
     * Spring Data JPA automatically generates the query based on method name
     * 
     * @param dayOfWeek the day of the week (0=Monday, 1=Tuesday, etc.)
     * @return list of classes for the specified day
     */
    List<ClassSchedule> findByDayOfWeek(Integer dayOfWeek);

    /**
     * Find classes by subject - demonstrates method naming convention
     * 
     * @param subject the subject name
     * @return list of classes for the specified subject
     */
    List<ClassSchedule> findBySubject(String subject);

    /**
     * Find classes by instructor - demonstrates method naming convention
     * 
     * @param instructor the instructor name
     * @return list of classes for the specified instructor
     */
    List<ClassSchedule> findByInstructor(String instructor);

    /**
     * Find classes by room - demonstrates method naming convention
     * 
     * @param room the room location
     * @return list of classes for the specified room
     */
    List<ClassSchedule> findByRoom(String room);

    /**
     * Find classes with time overlap - demonstrates custom @Query annotation
     * This method finds classes that have overlapping time schedules
     * 
     * @param dayOfWeek the day of the week
     * @param startTime the start time
     * @param endTime the end time
     * @return list of conflicting classes
     */
    @Query("SELECT cs FROM ClassSchedule cs WHERE cs.dayOfWeek = :dayOfWeek " +
           "AND ((cs.startTime < :endTime AND cs.endTime > :startTime))")
    List<ClassSchedule> findConflictingClasses(@Param("dayOfWeek") Integer dayOfWeek,
                                             @Param("startTime") LocalTime startTime,
                                             @Param("endTime") LocalTime endTime);

    /**
     * Find classes by time range - demonstrates custom @Query annotation
     * 
     * @param dayOfWeek the day of the week
     * @param startTime the start time
     * @param endTime the end time
     * @return list of classes within the time range
     */
    @Query("SELECT cs FROM ClassSchedule cs WHERE cs.dayOfWeek = :dayOfWeek " +
           "AND cs.startTime >= :startTime AND cs.endTime <= :endTime")
    List<ClassSchedule> findByTimeRange(@Param("dayOfWeek") Integer dayOfWeek,
                                       @Param("startTime") LocalTime startTime,
                                       @Param("endTime") LocalTime endTime);

    /**
     * Count classes by day - demonstrates aggregate functions
     * 
     * @param dayOfWeek the day of the week
     * @return count of classes for the specified day
     */
    long countByDayOfWeek(Integer dayOfWeek);

    /**
     * Find classes by multiple criteria - demonstrates method naming convention
     * 
     * @param dayOfWeek the day of the week
     * @param instructor the instructor name
     * @return list of classes matching both criteria
     */
    List<ClassSchedule> findByDayOfWeekAndInstructor(Integer dayOfWeek, String instructor);
}

