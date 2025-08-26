/*
 * Axelor Business Solutions
 *
 * Copyright (C) 2005-2025 Axelor (<http://axelor.com>).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.axelor.apps.base.db.repo;

import com.axelor.apps.base.db.IndicatorConfig;
import com.axelor.i18n.I18n;
import com.axelor.meta.db.MetaView;
import com.axelor.meta.db.repo.MetaViewRepository;
import com.axelor.meta.loader.XMLViews;
import com.axelor.meta.schema.views.ChartView;
import com.axelor.meta.schema.views.ChartView.ChartCategory;
import com.axelor.meta.schema.views.ChartView.ChartSeries;
import com.axelor.meta.schema.views.DataSet;
import com.google.inject.Inject;
import java.util.List;
import java.util.Objects;

public class IndicatorConfigBaseRepository extends IndicatorConfigRepository {

  protected final MetaViewRepository metaViewRepository;

  @Inject
  public IndicatorConfigBaseRepository(MetaViewRepository metaViewRepository) {
    this.metaViewRepository = metaViewRepository;
  }

  @Override
  public IndicatorConfig save(IndicatorConfig entity) {
    final IndicatorConfig config = super.save(entity);

    if (!config.getDisplayBarChart()) {
      return config;
    }
    final String chartName = String.format("indicator-result-chart-%d", config.getId());
    final ChartView chartView = buildChartView(chartName, config);
    final String xml = XMLViews.toXml(chartView, true);
    MetaView metaView =
        Objects.requireNonNullElseGet(metaViewRepository.findByName(chartName), MetaView::new);
    metaView.setName(chartName);
    metaView.setType(chartView.getType());
    metaView.setTitle(chartView.getName());
    metaView.setXml(xml);
    metaViewRepository.save(metaView);

    return config;
  }

  protected ChartView buildChartView(String chartName, IndicatorConfig config) {
    final ChartView chart = new ChartView();
    chart.setName(chartName);
    chart.setTitle(config.getName());

    final DataSet dataSet = new DataSet();
    dataSet.setType("jpql");
    dataSet.setText(buildDataSetQuery(config));
    chart.setDataSet(dataSet);

    final ChartCategory category = new ChartCategory();
    category.setKey("date");
    category.setType("month");
    chart.setCategory(category);

    final ChartSeries series = new ChartSeries();
    series.setKey("indicator");
    series.setType("bar");
    series.setTitle(I18n.get("Indicator"));
    chart.setSeries(List.of(series));

    return chart;
  }

  protected String buildDataSetQuery(IndicatorConfig config) {
    Integer lastN = config.getForLastNResults();
    StringBuilder query =
        new StringBuilder()
            .append("SELECT self.indicator AS indicator, ")
            .append("self.indicatorResult.date AS date ")
            .append("FROM IndicatorResultLine self ")
            .append(
                String.format("WHERE self.indicatorResult.indicatorConfig = %d ", config.getId()))
            .append("AND self.relatedId = :id ")
            .append("ORDER BY self.indicatorResult.date DESC ");
    return query.toString();
  }
}
