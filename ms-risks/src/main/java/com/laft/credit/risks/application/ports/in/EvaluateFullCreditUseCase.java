package com.laft.credit.risks.application.ports.in;

import com.laft.credit.risks.domain.FullEvaluationResult;

public interface EvaluateFullCreditUseCase {
    FullEvaluationResult evaluate(String cedula, double amount, int years, double salary, String lang);
}
