package com.example.brcme.Testing.systems;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.WebRequest;

@Controller
@RequestMapping("/api/v1/systems")
public class SystemController {
	final static Logger LOG = LoggerFactory.getLogger(SystemController.class);
	
	@GetMapping("/health")
	public ResponseEntity<String> getHealth(WebRequest request) {
		LOG.info("Description: {}", request.getDescription(true));
		return ResponseEntity.ok(request.getDescription(true));
	}
}
