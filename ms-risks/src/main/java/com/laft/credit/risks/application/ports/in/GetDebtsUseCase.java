package com.laft.credit.risks.application.ports.in;

import com.laft.credit.risks.domain.Debt;
import java.util.List;

public interface GetDebtsUseCase {
    List<Debt> getDebts(String cedula);
}
