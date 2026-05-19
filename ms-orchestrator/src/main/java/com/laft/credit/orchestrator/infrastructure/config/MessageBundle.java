package com.laft.credit.orchestrator.infrastructure.config;

import java.util.HashMap;
import java.util.Map;

public class MessageBundle {
    private static final Map<String, Map<String, String>> messages = new HashMap<>();

    static {
        Map<String, String> en = new HashMap<>();
        en.put("CLIENT_NOT_REGISTERED", "Client not registered in system");
        en.put("INVALID_DNI", "Invalid Ecuadorian DNI");
        en.put("APPROVED_MSG", "Credit approved successfully");
        en.put("REJECTED_MSG", "Failed risk or capacity rules");
        messages.put("en", en);

        Map<String, String> es = new HashMap<>();
        es.put("CLIENT_NOT_REGISTERED", "Cliente no registrado en el sistema");
        es.put("INVALID_DNI", "Cédula Ecuatoriana inválida");
        es.put("APPROVED_MSG", "Crédito aprobado exitosamente");
        es.put("REJECTED_MSG", "No cumple con reglas de riesgo o capacidad");
        messages.put("es", es);
    }

    public static String getMessage(String key, String lang) {
        String language = (lang == null || !messages.containsKey(lang.toLowerCase())) ? "es" : lang.toLowerCase();
        return messages.get(language).getOrDefault(key, key);
    }
}
