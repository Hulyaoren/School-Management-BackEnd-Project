package com.project.schoolmanagment.repository.business;

import com.project.schoolmanagment.entity.concretes.business.Meeting;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MeetingRepository extends JpaRepository<Meeting,Long> {

    List<Meeting> findByStudentList_IdEquals(Long studentId);
    List<Meeting> getByAdvisoryTeacher_IdEquals(Long id);
    List<Meeting> getByAdvisoryTeacher_IdEquals(Long id, Pageable pageable);


}
