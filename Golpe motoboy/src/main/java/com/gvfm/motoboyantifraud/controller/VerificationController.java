
package com.gvfm.motoboyantifraud.controller;

import com.gvfm.motoboyantifraud.dto.VerificationRequest;
import com.gvfm.motoboyantifraud.service.VerificationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/verify")
public class VerificationController {
    private final VerificationService service;

    public VerificationController(VerificationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VerificationService.VerificationOutcome> verify(@Valid @RequestBody VerificationRequest req) {
        VerificationService.VerificationOutcome out = service.verify(req.getClaimType(), req.getNarrative());
        return ResponseEntity.ok(out);
    }
}
