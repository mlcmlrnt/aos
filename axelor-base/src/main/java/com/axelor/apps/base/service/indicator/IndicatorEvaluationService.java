package com.axelor.apps.base.service.indicator;

import com.axelor.apps.base.db.IndicatorConfig;
import com.axelor.apps.base.db.IndicatorResultLine;
import com.axelor.apps.base.service.indicator.evaluator.ExpressionEvaluator;
import com.axelor.db.Model;
import java.util.Map;

public interface IndicatorEvaluationService {
  void evaluateIndicator(
      IndicatorConfig config,
      ExpressionEvaluator evaluator,
      Model model,
      IndicatorResultLine line,
      Map<String, Object> params);

  void evaluateTarget(
      IndicatorConfig config, Model model, IndicatorResultLine line, Map<String, Object> params);

  void evaluateAlert(
      IndicatorConfig config, Model model, IndicatorResultLine line, Map<String, Object> params);
}
