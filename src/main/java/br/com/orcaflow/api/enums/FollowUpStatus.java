package br.com.orcaflow.api.enums;

public enum FollowUpStatus {
    PENDENTE("pendente"),
    FEITO("feito"),
    ATRASADO("atrasado");

    private final String apiValue;

    FollowUpStatus(String apiValue) {
        this.apiValue = apiValue;
    }

    public String getApiValue() {
        return apiValue;
    }

    public static FollowUpStatus fromApiValue(String value) {
        if (value == null || value.isBlank()) return PENDENTE;
        for (FollowUpStatus status : values()) {
            if (status.apiValue.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status de follow-up inválido: " + value);
    }
}
