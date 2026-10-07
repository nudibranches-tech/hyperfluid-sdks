// this file is @generated
/**
 * Bounded chart vocabulary, kept close to Vega-Lite mark semantics so the
 * renderer can be swapped without respecifying every dashboard.
 */
export const ChartType = {
  Bar: "bar",
  Line: "line",
  Area: "area",
  Pie: "pie",
  Scatter: "scatter",
  Table: "table",
  Stat: "stat",
  Text: "text",
  Combo: "combo",
} as const;
export type ChartType = (typeof ChartType)[keyof typeof ChartType] | (string & {});

/** Converts `ChartType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChartTypeSerializer = {
  parse(json: any): ChartType {
    return json;
  },

  serialize(value: ChartType): any {
    return value;
  },
};
