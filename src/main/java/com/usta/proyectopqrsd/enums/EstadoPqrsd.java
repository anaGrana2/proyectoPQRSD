package com.usta.proyectopqrsd.enums;

import java.util.LinkedHashMap;
import java.util.Map;

public enum EstadoPqrsd {
    RADICADO("Radicado"),
    EN_TRAMITE("En trámite"),
    RESPONDIDO("Respondido"),
    EXTEMPORANEO("Extemporáneo"),
    CERRADO("Cerrado"),
    ASIGNANDO("Asignando"),
    PAUSA("Pausa"),
    REASIGNANDO("Reasignando");

    private final String displayName;

    EstadoPqrsd(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    // Método estático para obtener todos los nombres en un Map (clave = enum.name(), valor = displayName)
    public static Map<String, String> getDisplayNames() {
        Map<String, String> map = new LinkedHashMap<>();
        for (EstadoPqrsd estado : EstadoPqrsd.values()) {
            map.put(estado.name(), estado.getDisplayName());
        }
        return map;
    }
}