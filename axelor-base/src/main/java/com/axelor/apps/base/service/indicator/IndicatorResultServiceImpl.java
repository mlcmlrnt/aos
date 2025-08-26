package com.axelor.apps.base.service.indicator;

import com.axelor.apps.base.db.IndicatorConfig;
import com.axelor.apps.base.db.IndicatorResult;
import com.axelor.apps.base.db.repo.IndicatorResultRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.LocalDate;

@Singleton
public class IndicatorResultServiceImpl implements IndicatorResultService {

  private final IndicatorResultRepository resultRepo;

  @Inject
  public IndicatorResultServiceImpl(IndicatorResultRepository resultRepo) {
    this.resultRepo = resultRepo;
  }

  @Override
  public IndicatorResult initParent(IndicatorConfig config, LocalDate iterationDate) {
    IndicatorResult parent = new IndicatorResult();
    parent.setIndicatorConfig(config);
    parent.setDate(iterationDate);
    return resultRepo.save(parent);
  }

  @Override
  public void updateQueryLog(IndicatorResult result, String message) {
    result.setQueryLog(message);
    resultRepo.save(result);
  }
}
