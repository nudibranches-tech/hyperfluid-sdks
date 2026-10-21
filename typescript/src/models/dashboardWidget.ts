// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type WidgetChart, WidgetChartSerializer } from "./widgetChart.js";
import { type WidgetLayout, WidgetLayoutSerializer } from "./widgetLayout.js";
/**
 * A widget takes its data from exactly one source (text widgets, which carry
 * markdown only, from none):
 * - SQL: `data_dock_id` + `sql`, run through Bifrost as the viewer;
 * - app metrics: `container_app_id` + `promql`, run against the app's own
 *   custom metrics through the tenant-scoped monitoring API (ADR-0051).
 *
 * The source is a set of optional fields rather than a tagged enum so every
 * widget already stored in `dashboards.widgets` (top-level `data_dock_id` and
 * `sql`) deserialises untouched, with no migration and no `#[serde(untagged)]`
 * fallback. [`DashboardWidget::source`] gives the typed view; `spec.rs`
 * enforces "exactly one source" on save.
 */
export interface DashboardWidget {
  chart: WidgetChart;
  /**
   * Metrics source: the Container App whose custom metrics the widget
   * charts. Must belong to the dashboard's organization and Harbor.
   */
  containerAppId?: string | null | undefined;
  /**
   * SQL source: the Data Dock the widget's SQL runs against (via Bifrost,
   * as the viewer). Absent on metrics and text widgets.
   */
  dataDockId?: string | null | undefined;
  id: string;
  layout: WidgetLayout;
  /**
   * Metrics source: a PromQL expression (at most 2000 characters), confined
   * server-side to the app's own series.
   */
  promql?: string | null | undefined;
  /**
   * SQL source: a single SELECT statement (Trino SQL). Validated at save AND
   * at execution — the widget of a shared dashboard must never run writes.
   * Empty on metrics and text widgets.
   */
  sql?: string | undefined;
  title: string;
}

/** Converts `DashboardWidget` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardWidgetSerializer = {
  parse(json: any, path = "$"): DashboardWidget {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "chart",
        "container_app_id",
        "data_dock_id",
        "id",
        "layout",
        "promql",
        "sql",
        "title",
      ]),
      chart: WidgetChartSerializer.parse(json["chart"], decodePath(path, "chart")),
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      dataDockId:
        json["data_dock_id"] != null
          ? decodeString(json["data_dock_id"], path, "data_dock_id")
          : json["data_dock_id"],
      id: decodeString(json["id"], path, "id"),
      layout: WidgetLayoutSerializer.parse(json["layout"], decodePath(path, "layout")),
      promql:
        json["promql"] != null
          ? decodeString(json["promql"], path, "promql")
          : json["promql"],
      sql: json["sql"] != null ? decodeString(json["sql"], path, "sql") : undefined,
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: DashboardWidget): any {
    return {
      ...extraProperties(value, [
        "chart",
        "containerAppId",
        "dataDockId",
        "id",
        "layout",
        "promql",
        "sql",
        "title",
      ]),
      chart: WidgetChartSerializer.serialize(value.chart),
      container_app_id: value.containerAppId,
      data_dock_id: value.dataDockId,
      id: value.id,
      layout: WidgetLayoutSerializer.serialize(value.layout),
      promql: value.promql,
      sql: value.sql,
      title: value.title,
    };
  },
};
