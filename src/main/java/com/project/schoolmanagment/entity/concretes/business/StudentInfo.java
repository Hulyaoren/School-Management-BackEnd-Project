package com.project.schoolmanagment.entity.concretes.business;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.schoolmanagment.entity.concretes.user.User;
import com.project.schoolmanagment.entity.enums.Note;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.aspectj.weaver.ast.Not;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer absentee;

    private Double midtermExam;

    private Double finalExam;

    private String infoNote;

    private Double examAverage;

    @Enumerated(EnumType.STRING)
    private Note letterGrade;

    @JsonIgnore
    @ManyToMany
    private User teacher;

    @JsonIgnore
    @ManyToMany
    private User student;

    @ManyToMany
    private Lesson lesson;

    @OneToOne
    private EducationTerm educationTerm;
}
