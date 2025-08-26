package com.axelor.apps.base.service.indicator;

import com.axelor.apps.base.db.IndicatorConfig;
import com.axelor.apps.base.db.IndicatorResult;
import com.axelor.apps.base.service.indicator.evaluator.ExpressionEvaluator;
import com.axelor.db.Model;
import java.time.LocalDate;
import java.util.List;

public interface IndicatorResultLineService {
  void createLines(
      IndicatorConfig config,
      IndicatorResult parent,
      List<? extends Model> records,
      ExpressionEvaluator evaluator,
      LocalDate iterationDate);
}
