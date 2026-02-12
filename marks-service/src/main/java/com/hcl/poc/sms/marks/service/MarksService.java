package com.hcl.poc.sms.marks.service;

import com.hcl.poc.sms.marks.dto.MarksDTO;
import com.hcl.poc.sms.marks.dto.MarksRequestDTO;
import com.hcl.poc.sms.marks.entity.MarksEntity;
import org.springframework.stereotype.Service;

@Service
public interface MarksService {

	MarksEntity save(MarksRequestDTO requestDTO);

	MarksEntity update(Long id, MarksRequestDTO requestDTO);

	MarksDTO getById(Long studentId);

}
