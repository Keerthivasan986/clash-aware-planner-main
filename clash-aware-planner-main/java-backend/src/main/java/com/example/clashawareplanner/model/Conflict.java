package com.example.clashawareplanner.model;

import jakarta.persistence.*;

/**
 * Conflict Entity - represents a scheduling conflict between two classes
 * 
 * This class demonstrates several Java concepts:
 * - JPA Entity with composite relationships
 * - @ManyToOne relationships
 * - Constructor overloading
 * - Java Generics and collections
 * - Method overriding
 */
@Entity
@Table(name = "conflicts")
public class Conflict {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * First conflicting class - demonstrates @ManyToOne relationship
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "first_class_id", nullable = false)
    private ClassSchedule firstClass;

    /**
     * Second conflicting class - demonstrates @ManyToOne relationship
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "second_class_id", nullable = false)
    private ClassSchedule secondClass;

    /**
     * Conflict type - demonstrates enum usage
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "conflict_type")
    private ConflictType conflictType;

    /**
     * Default constructor - required by JPA
     */
    public Conflict() {
    }

    /**
     * Constructor with parameters - demonstrates constructor overloading
     * 
     * @param firstClass the first conflicting class
     * @param secondClass the second conflicting class
     * @param conflictType the type of conflict
     */
    public Conflict(ClassSchedule firstClass, ClassSchedule secondClass, ConflictType conflictType) {
        this.firstClass = firstClass;
        this.secondClass = secondClass;
        this.conflictType = conflictType;
    }

    // Getter and Setter methods - demonstrates encapsulation
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ClassSchedule getFirstClass() {
        return firstClass;
    }

    public void setFirstClass(ClassSchedule firstClass) {
        this.firstClass = firstClass;
    }

    public ClassSchedule getSecondClass() {
        return secondClass;
    }

    public void setSecondClass(ClassSchedule secondClass) {
        this.secondClass = secondClass;
    }

    public ConflictType getConflictType() {
        return conflictType;
    }

    public void setConflictType(ConflictType conflictType) {
        this.conflictType = conflictType;
    }

    /**
     * Override toString method - demonstrates method overriding
     * 
     * @return string representation of the object
     */
    @Override
    public String toString() {
        return "Conflict{" +
                "id=" + id +
                ", firstClass=" + firstClass.getSubject() +
                ", secondClass=" + secondClass.getSubject() +
                ", conflictType=" + conflictType +
                '}';
    }
}

/**
 * ConflictType Enum - represents different types of scheduling conflicts
 * 
 * This enum demonstrates several Java concepts:
 * - Enum definition and usage
 * - Enum constants with values
 */
enum ConflictType {
    TIME_OVERLAP("Time Overlap"),
    ROOM_CONFLICT("Room Conflict"),
    INSTRUCTOR_CONFLICT("Instructor Conflict");

    private final String description;

    /**
     * Enum constructor - demonstrates enum constructors
     * 
     * @param description the description of the conflict type
     */
    ConflictType(String description) {
        this.description = description;
    }

    /**
     * Get description - demonstrates enum methods
     * 
     * @return the description of the conflict type
     */
    public String getDescription() {
        return description;
    }
}

