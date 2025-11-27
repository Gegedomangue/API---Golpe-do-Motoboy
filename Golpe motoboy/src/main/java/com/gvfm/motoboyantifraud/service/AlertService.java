
package com.gvfm.motoboyantifraud.service;

import com.gvfm.motoboyantifraud.entity.Alert;
import com.gvfm.motoboyantifraud.dto.AlertRequest;
import com.gvfm.motoboyantifraud.repository.AlertRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlertService {
    private final AlertRepository repository;

    public AlertService(AlertRepository repository) {
        this.repository = repository;
    }

    public Alert createAlert(AlertRequest req, int riskScore, boolean suspectedMotoboy) {
        Alert alert = new Alert();
        alert.setPhoneNumber(req.getPhoneNumber());
        alert.setContactMethod(req.getContactMethod());
        alert.setMessageSummary(req.getMessageSummary());
        alert.setRiskScore(riskScore);
        alert.setSuspectedMotoboy(suspectedMotoboy);
        return repository.save(alert);
    }

    public List<Alert> getAllAlerts() {
        return repository.findAll();
    }

    public Alert getAlertById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
