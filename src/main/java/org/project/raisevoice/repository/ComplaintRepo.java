package org.project.raisevoice.repository;

import org.project.raisevoice.entity.ComplaintEntity;
import org.project.raisevoice.entity.ComplaintStatus;
import org.project.raisevoice.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepo
        extends JpaRepository<ComplaintEntity, Long> {

    List<ComplaintEntity> findByUser(UserEntity user);
    List<ComplaintEntity> findByUserEmail(String email);
    List<ComplaintEntity> findByAssignedStaffEmail(String email);
    List<ComplaintEntity> findByStatus(ComplaintStatus status);

    List<ComplaintEntity> findByCategory(String category);
}