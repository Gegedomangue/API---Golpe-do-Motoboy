
package com.gvfm.motoboyantifraud.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class VerificationService {
    public enum Result { FRAUD, LEGIT }

    public static class VerificationOutcome {
        public Result result;
        public List<String> reasons = new ArrayList<>();
    }

    public VerificationOutcome verify(String claimType, String narrative) {
        VerificationOutcome out = new VerificationOutcome();
        String text = narrative.toLowerCase();
        String ct = claimType.toLowerCase();

        if (ct.contains("coleta") || text.contains("motoboy") || text.contains("entregador")) {
            out.result = Result.FRAUD;
            out.reasons.add("Banco não envia motoboy para coletar cartões.");
        }
        if (text.contains("senha") || text.contains("cvv") || text.contains("codigo") || text.contains("código")) {
            out.result = Result.FRAUD;
            out.reasons.add("Pedido de senha ou código caracteriza fraude.");
        }
        if (out.result == null) {
            out.result = Result.LEGIT;
            out.reasons.add("Nenhuma regra de fraude detectada. Confirme com o banco.");
        }
        return out;
    }
}
