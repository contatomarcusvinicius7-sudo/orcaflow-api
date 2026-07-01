package br.com.orcaflow.api.enums;

public enum ClientStatus {
    ATIVO("ativo"),
    INATIVO("inativo"),
    LEAD("lead");

    private final String apiValue;

    ClientStatus(String apiValue) {
        this.apiValue = apiValue;
    }

    public String getApiValue() {
        return apiValue;
    }

    public static ClientStatus fromApiValue(String value) {
        if (value == null || value.isBlank()) return LEAD;
        for (ClientStatus status : values()) {
            if (status.apiValue.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status de cliente inválido: " + value);
    }
}
