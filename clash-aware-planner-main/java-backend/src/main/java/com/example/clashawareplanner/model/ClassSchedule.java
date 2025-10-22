package com.example.clashawareplanner.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalTime;

/**
 * ClassSchedule Entity - represents a scheduled class in the timetable
 * 
 * This class demonstrates several Java concepts:
 * - JPA Entity annotations (@Entity, @Table, @Id, @GeneratedValue)
 * - Java Bean validation (@NotBlank, @NotNull, @Pattern)
 * - Encapsulation with private fields and public getters/setters
 * - Java Generics with LocalTime
 * - Constructor overloading
 * - toString() method override
 */
@Entity
@Table(name = "class_schedules")
public class ClassSchedule {

    /**
     * Primary key - demonstrates @Id and @GeneratedValue annotations
     * Uses AUTO_INCREMENT strategy for database
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Subject name - demonstrates validation constraints
     */
    @NotBlank(message = "Subject is required")
    @Column(name = "subject", nullable = false)
    private String subject;

    /**
     * Day of the week (0=Monday, 1=Tuesday, etc.)
     * Demonstrates validation constraints and column mapping
     */
    @NotNull(message = "Day is required")
    @Column(name = "day_of_week", nullable = false)
    private Integer dayOfWeek;

    /**
     * Start time - demonstrates Java 8+ LocalTime usage
     */
    @NotNull(message = "Start time is required")
    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    /**
     * End time - demonstrates Java 8+ LocalTime usage
     */
    @NotNull(message = "End time is required")
    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    /**
     * Instructor name - demonstrates optional fields
     */
    @Column(name = "instructor")
    private String instructor;

    /**
     * Room or location - demonstrates optional fields
     */
    @Column(name = "room")
    private String room;

    /**
     * Default constructor - required by JPA
     * Demonstrates Java constructor concepts
     */
    public ClassSchedule() {
    }

    /**
     * Constructor with parameters - demonstrates constructor overloading
     * 
     * @param subject the subject name
     * @param dayOfWeek the day of the week
     * @param startTime the start time
     * @param endTime the end time
     * @param instructor the instructor name
     * @param room the room location
     */
    public ClassSchedule(String subject, Integer dayOfWeek, LocalTime startTime, 
                        LocalTime endTime, String instructor, String room) {
        this.subject = subject;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.instructor = instructor;
        this.room = room;
    }

    // Getter and Setter methods - demonstrates encapsulation
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Integer getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(Integer dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    /**
     * Override toString method - demonstrates method overriding
     * 
     * @return string representation of the object
     */
    @Override
    public String toString() {
        return "ClassSchedule{" +
                "id=" + id +
                ", subject='" + subject + '\'' +
                ", dayOfWeek=" + dayOfWeek +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", instructor='" + instructor + '\'' +
                ", room='" + room + '\'' +
                '}';
    }
}

