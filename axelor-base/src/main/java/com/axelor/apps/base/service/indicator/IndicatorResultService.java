package com.axelor.apps.base.service.indicator;

import com.axelor.apps.base.db.IndicatorConfig;
import com.axelor.apps.base.db.IndicatorResult;
import java.time.LocalDate;

public interface IndicatorResultService {
  IndicatorResult initParent(IndicatorConfig config, LocalDate iterationDate);

  void updateQueryLog(IndicatorResult result, String message);
}
