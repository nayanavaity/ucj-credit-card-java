package com.icici.ucj.controller;

import com.icici.ucj.model.CreditCardApplication;
import com.icici.ucj.service.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * REST Controller - Credit Card Application API
 * ICICI Bank UCJ Platform
 * Author: Nayana Vaity
 */
@RestController
@RequestMapping("/api/v1/applications")
@CrossOrigin(origins = {"https://ucj.icicibank.com", "http://localhost:3000"})
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    // POST /api/v1/applications - Submit new application
    @PostMapping
    public ResponseEntity<Map<String, Object>> submit(
            @Valid @RequestBody CreditCardApplication request) {
        CreditCardApplication saved = service.submitApplication(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
            "applicationId",  saved.getId(),
            "applicationRef", saved.getApplicationRef(),
            "status",         saved.getStatus(),
            "message",        "Application submitted. SMS sent to " + saved.getMobileNumber()
        ));
    }

    // GET /api/v1/applications/{id}
    @GetMapping("/{id}")
    public ResponseEntity<CreditCardApplication> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/v1/applications/pan/{pan}
    @GetMapping("/pan/{pan}")
    public ResponseEntity<?> getByPan(@PathVariable String pan) {
        return ResponseEntity.ok(service.findByPan(pan.toUpperCase()));
    }

    // GET /api/v1/applications?status=PENDING&page=0&size=20
    @GetMapping
    public ResponseEntity<Page<CreditCardApplication>> getAll(
            @RequestParam(defaultValue = "PENDING") String status,
            @RequestParam(defaultValue = "0")       int page,
            @RequestParam(defaultValue = "20")      int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdDate"));
        return ResponseEntity.ok(
            service.findByStatus(CreditCardApplication.Status.valueOf(status), pageable));
    }

    // PATCH /api/v1/applications/{id}/status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateStatus(
            @PathVariable Long id,
            @RequestBody  Map<String, String> body) {
        CreditCardApplication updated = service.updateStatus(
            id,
            CreditCardApplication.Status.valueOf(body.get("status")),
            body.getOrDefault("remarks", ""),
            body.getOrDefault("agentId", "SYSTEM")
        );
        return ResponseEntity.ok(Map.of(
            "applicationId", updated.getId(),
            "newStatus",     updated.getStatus(),
            "updatedAt",     updated.getUpdatedDate().toString()
        ));
    }

    // POST /api/v1/applications/{id}/credit-check - Async CIBIL check
    @PostMapping("/{id}/credit-check")
    public ResponseEntity<Map<String, String>> triggerCreditCheck(@PathVariable Long id) {
        service.triggerCreditCheckAsync(id);
        return ResponseEntity.accepted().body(Map.of(
            "message", "Credit check initiated. Result will update within 2 minutes."
        ));
    }

    // GET /api/v1/applications/summary - Management dashboard
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getDailySummary() {
        return ResponseEntity.ok(service.getDailySummary());
    }
}
