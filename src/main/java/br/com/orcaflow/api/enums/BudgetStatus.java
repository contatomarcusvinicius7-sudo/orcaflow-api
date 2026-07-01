package br.com.orcaflow.api.enums;

public enum BudgetStatus {
    NOVO_LEAD("novo_lead"),
    MEDIDAS_PROJETO("medidas_projeto"),
    ORCAMENTO_ENVIADO("orcamento_enviado"),
    FOLLOW_UP("follow_up"),
    FECHADO("fechado"),
    PERDIDO("perdido");

    private final String apiValue;

    BudgetStatus(String apiValue) {
        this.apiValue = apiValue;
    }

    public String getApiValue() {
        return apiValue;
    }

    public static BudgetStatus fromApiValue(String value) {
        if (value == null || value.isBlank()) return ORCAMENTO_ENVIADO;
        for (BudgetStatus status : values()) {
            if (status.apiValue.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status de orçamento inválido: " + value);
    }
}
