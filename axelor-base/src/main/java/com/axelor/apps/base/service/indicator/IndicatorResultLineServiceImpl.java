package com.axelor.apps.base.service.indicator;

import com.axelor.apps.base.db.IndicatorConfig;
import com.axelor.apps.base.db.IndicatorResult;
import com.axelor.apps.base.db.IndicatorResultLine;
import com.axelor.apps.base.db.repo.IndicatorResultLineRepository;
import com.axelor.apps.base.service.indicator.evaluator.ExpressionEvaluator;
import com.axelor.db.Model;
import com.axelor.meta.db.MetaModel;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Singleton
public class IndicatorResultLineServiceImpl implements IndicatorResultLineService {

  private final IndicatorResultLineRepository lineRepo;
  private final IndicatorEvaluationService evaluationService;

  @Inject
  public IndicatorResultLineServiceImpl(
      IndicatorResultLineRepository lineRepo, IndicatorEvaluationService evaluationService) {
    this.lineRepo = lineRepo;
    this.evaluationService = evaluationService;
  }

  @Override
  public void createLines(
      IndicatorConfig config,
      IndicatorResult parent,
      List<? extends Model> records,
      ExpressionEvaluator evaluator,
      LocalDate iterationDate) {

    if (records.isEmpty()) {
      return;
    }

    MetaModel targetModel = config.getTargetModel();
    Map<String, Object> params = new HashMap<>();
    params.put("_iterationDate", iterationDate);

    for (Model record : records) {
      IndicatorResultLine line = new IndicatorResultLine();
      line.setIndicatorResult(parent);
      line.setMetaModel(targetModel);
      line.setRelatedId(record.getId());

      evaluationService.evaluateIndicator(config, evaluator, record, line, params);
      evaluationService.evaluateTarget(config, record, line, params);
      evaluationService.evaluateAlert(config, record, line, params);

      lineRepo.save(line);
    }
  }
}
