package com.example.studentgroup.repository;

import com.example.studentgroup.model.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    boolean existsByName(String name);
    
    List<Group> findByCourse(Integer course);
    
    List<Group> findBySpecialityId(Long specialityId);
    
    @Query("SELECT g FROM Group g WHERE g.speciality.id = :specialityId AND g.course = :course")
    List<Group> findBySpecialityAndCourse(@Param("specialityId") Long specialityId, @Param("course") Integer course);
}