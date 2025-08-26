package com.axelor.apps.base.service.indicator;

import com.axelor.apps.base.AxelorException;
import com.axelor.apps.base.db.IndicatorConfig;
import java.util.Collection;

public interface IndicatorService {
  void generateAll() throws AxelorException;

  void generateAll(Collection<IndicatorConfig> configs) throws AxelorException;

  void generate(IndicatorConfig config) throws AxelorException;
}
