package br.com.orcaflow.api.dto;

import java.math.BigDecimal;

public record DashboardStatsResponse(
        long openBudgets,
        BigDecimal negotiatingValue,
        long closedThisMonth,
        long pendingFollowUps
) {}
