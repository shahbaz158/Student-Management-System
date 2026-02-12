package com.hcl.poc.sms.marks.controller;

import com.hcl.poc.sms.marks.dto.MarksDTO;
import com.hcl.poc.sms.marks.dto.MarksRequestDTO;
import com.hcl.poc.sms.marks.entity.MarksEntity;
import com.hcl.poc.sms.marks.service.MarksService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/marks")
public class MarksController {

	@Autowired
	private MarksService marksService;

	private static final Logger logger = LoggerFactory.getLogger(MarksController.class);

	@PostMapping()
	public ResponseEntity<MarksEntity> save(@RequestBody MarksRequestDTO requestDTO) {

		MarksEntity response = marksService.save(requestDTO);
		if (response != null) {
			return ResponseEntity.ok(response);
		} else
			return (ResponseEntity<MarksEntity>) ResponseEntity.internalServerError();
	}

	@GetMapping("/{id}")
	public ResponseEntity<MarksDTO> getById(@PathVariable("id") Long id) {

		MarksDTO response = marksService.getById(id);

		if (response != null) {
			return ResponseEntity.ok(response);
		} else
			return (ResponseEntity<MarksDTO>) ResponseEntity.notFound();

	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody MarksRequestDTO requestDTO) {

		MarksEntity response = marksService.update(id, requestDTO);

		if (response != null) {
			return ResponseEntity.ok(response);
		} else
			return (ResponseEntity<MarksEntity>) ResponseEntity.internalServerError();

	}
}
