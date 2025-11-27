
package com.gvfm.motoboyantifraud.repository;

import com.gvfm.motoboyantifraud.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository extends JpaRepository<Alert, Long> {
}
