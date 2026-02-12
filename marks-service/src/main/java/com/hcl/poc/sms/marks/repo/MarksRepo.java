package com.hcl.poc.sms.marks.repo;

import com.hcl.poc.sms.marks.entity.MarksEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface MarksRepo extends JpaRepository<MarksEntity, Long> {

	Optional<MarksEntity> findByStudentId(Long studentId);
}
