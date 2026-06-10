package com.icici.ucj.service;

import com.icici.ucj.model.CreditCardApplication;
import com.icici.ucj.model.CreditCardApplication.*;
import org.slf4j.*;
import org.springframework.data.domain.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.*;

/**
 * Business Logic - Credit Card Application Processing
 * ICICI Bank UCJ Platform
 * Author: Nayana Vaity
 *
 * Key features:
 * - Income eligibility validation per card type
 * - Duplicate PAN+CardType check
 * - Async CIBIL credit score check
 * - Daily management summary
 */
@Service
@Transactional
public class ApplicationService {

    private static final Logger log = LoggerFactory.getLogger(ApplicationService.class);

    // Submit new application
    public CreditCardApplication submitApplication(CreditCardApplication app) {
        if (!app.isEligibleForCard()) {
            throw new IllegalArgumentException(
                "Annual income does not meet minimum for " + app.getCardType());
        }
        app.setStatus(Status.PENDING);
        log.info("Application submitted: PAN={} Card={}", app.getPanNumber(), app.getCardType());
        // In production: repo.save(app);
        return app;
    }

    // Find by ID
    @Transactional(readOnly = true)
    public Optional<CreditCardApplication> findById(Long id) {
        // In production: return repo.findById(id);
        return Optional.empty();
    }

    // Find by PAN
    @Transactional(readOnly = true)
    public List<CreditCardApplication> findByPan(String pan) {
        // In production: return repo.findByPanNumberOrderByCreatedDateDesc(pan);
        return List.of();
    }

    // Find by status - paginated (agent queue)
    @Transactional(readOnly = true)
    public Page<CreditCardApplication> findByStatus(Status status, Pageable pageable) {
        // In production: return repo.findByStatusOrderByCreatedDateAsc(status, pageable);
        return Page.empty();
    }

    // Update application status
    public CreditCardApplication updateStatus(Long id, Status newStatus,
                                               String remarks, String agentId) {
        // In production: fetch from repo, update, save
        log.info("Status update: id={} status={} agent={} remarks={}", id, newStatus, agentId, remarks);
        throw new NoSuchElementException("Application " + id + " not found");
    }

    // Async CIBIL credit bureau check
    @Async
    public void triggerCreditCheckAsync(Long applicationId) {
        log.info("CIBIL check triggered for application: {}", applicationId);
        // In production:
        // 1. Set status = CREDIT_CHECK
        // 2. Call CIBIL/Experian REST API with PAN
        // 3. Update creditScore in DB
        // 4. Set status = UNDER_REVIEW or REJECTED based on score
        // 5. Send SMS notification to customer
    }

    // Daily summary for management dashboard
    @Transactional(readOnly = true)
    public Map<String, Object> getDailySummary() {
        // In production: query DB for today's stats
        return Map.of(
            "date",         LocalDate.now().toString(),
            "total",        0,
            "approved",     0,
            "rejected",     0,
            "pending",      0,
            "approvalRate", "0.0%"
        );
    }
}
