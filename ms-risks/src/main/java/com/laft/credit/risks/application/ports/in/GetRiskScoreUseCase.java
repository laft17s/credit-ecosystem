package com.laft.credit.risks.application.ports.in;

import com.laft.credit.risks.domain.RiskScore;

public interface GetRiskScoreUseCase {
    RiskScore getRiskScore(String cedula);
}
