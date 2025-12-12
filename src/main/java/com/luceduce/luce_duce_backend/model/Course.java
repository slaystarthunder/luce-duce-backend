package com.luceduce.luce_duce_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // Optional for now, but useful
    @Column(nullable = false)
    private String term; // e.g. "VT2025"

    protected Course() { }

    public Course(String name, String term) {
        this.name = name;
        this.term = term;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getTerm() { return term; }

    public void setName(String name) { this.name = name; }
    public void setTerm(String term) { this.term = term; }
}
