
package com.gvfm.motoboyantifraud.controller;

import com.gvfm.motoboyantifraud.dto.AlertRequest;
import com.gvfm.motoboyantifraud.entity.Alert;
import com.gvfm.motoboyantifraud.service.AlertService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {
    private final AlertService service;

    public AlertController(AlertService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Alert> create(@Valid @RequestBody AlertRequest req) {
        int riskScore = 0;
        String text = req.getMessageSummary().toLowerCase();
        if (text.contains("motoboy") || text.contains("entregador")) riskScore += 50;
        if (text.contains("senha") || text.contains("codigo")) riskScore += 50;
        boolean suspectedMotoboy = riskScore >= 50;
        Alert alert = service.createAlert(req, riskScore, suspectedMotoboy);
        return ResponseEntity.ok(alert);
    }

    @GetMapping
    public List<Alert> list() { return service.getAllAlerts(); }

    @GetMapping("/{id}")
    public ResponseEntity<Alert> get(@PathVariable Long id) {
        Alert alert = service.getAlertById(id);
        return alert != null ? ResponseEntity.ok(alert) : ResponseEntity.notFound().build();
    }
}
