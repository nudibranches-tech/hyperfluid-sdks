// this file is @generated
import { extraProperties } from "../json.js";
import { type KpiThreshold, KpiThresholdSerializer } from "./kpiThreshold.js";
import { type ValueFormat, ValueFormatSerializer } from "./valueFormat.js";

export interface ChartOptions {
  format?: ValueFormat | null | undefined;
  /** Show the legend (default true when there is more than one series). */
  legend?: boolean | null | undefined;
  /** Stack the y series instead of grouping them. */
  stacked?: boolean | null | undefined;
  /** Target line drawn on cartesian charts (issue #2959). */
  target?: number | null | undefined;
  /** Markdown body for a `text` widget (issue #2959). */
  text?: string | null | undefined;
  /** KPI thresholds for a `stat` widget, ascending by `at` (issue #2959). */
  thresholds?: KpiThreshold[] | undefined;
  /** Unit suffix rendered next to values (e.g. "€", "ms", "%"). */
  unit?: string | null | undefined;
  /** Treat the x column as time (temporal axis formatting). */
  xIsTime?: boolean | null | undefined;
}

/** Converts `ChartOptions` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChartOptionsSerializer = {
  parse(json: any): ChartOptions {
    return {
      ...extraProperties(json, [
        "format",
        "legend",
        "stacked",
        "target",
        "text",
        "thresholds",
        "unit",
        "x_is_time",
      ]),
      format:
        json["format"] != null
          ? ValueFormatSerializer.parse(json["format"])
          : json["format"],
      legend: json["legend"],
      stacked: json["stacked"],
      target: json["target"],
      text: json["text"],
      thresholds:
        json["thresholds"] != null
          ? json["thresholds"].map((item: any) => KpiThresholdSerializer.parse(item))
          : undefined,
      unit: json["unit"],
      xIsTime: json["x_is_time"],
    };
  },

  serialize(value: ChartOptions): any {
    return {
      ...extraProperties(value, [
        "format",
        "legend",
        "stacked",
        "target",
        "text",
        "thresholds",
        "unit",
        "xIsTime",
      ]),
      format:
        value.format != null
          ? ValueFormatSerializer.serialize(value.format)
          : value.format,
      legend: value.legend,
      stacked: value.stacked,
      target: value.target,
      text: value.text,
      thresholds:
        value.thresholds != null
          ? value.thresholds.map((item: any) => KpiThresholdSerializer.serialize(item))
          : undefined,
      unit: value.unit,
      x_is_time: value.xIsTime,
    };
  },
};
