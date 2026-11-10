// this file is @generated
import { decodeString } from "../decode.js";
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
export type ChartType = (typeof ChartType)[keyof typeof ChartType];

/** Converts `ChartType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChartTypeSerializer = {
  parse(json: any, path = "$"): ChartType {
    return decodeString(json, path) as ChartType;
  },

  serialize(value: ChartType | (string & {})): any {
    return value;
  },
};
