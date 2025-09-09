package com.usta.proyectopqrsd.enums;

import java.util.LinkedHashMap;
import java.util.Map;

public enum TipoPqrsd {

    PETICION_INTERES("Petición de interés"),
    PETICION_DOC("Petición de documentos"),
    CONSULTA("Consulta"),
    PETICION_AUTORIDAD("Petición a autoridad"),
    QUEJA("Queja"),
    RECLAMO("Reclamo"),
    SUGERENCIA("Sugerencia"),
    DENUNCIA_CORRUP("Denuncia de corrupción"),
    PETICION_SALUD_SEGURIDAD("Petición salud / seguridad"),
    PETICION_PERIODISTA("Petición periodista"),
    SOLI_INFORME_CONCEJAL("Solicitud de informe concejal");

    private final String displayName;

    TipoPqrsd(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    // Método estático para obtener todos los nombres en un Map (clave = enum.name(), valor = displayName)
    public static Map<String, String> getDisplayNames() {
        Map<String, String> map = new LinkedHashMap<>();
        for (TipoPqrsd tipo : TipoPqrsd.values()) {
            map.put(tipo.name(), tipo.getDisplayName());
        }
        return map;
    }
}