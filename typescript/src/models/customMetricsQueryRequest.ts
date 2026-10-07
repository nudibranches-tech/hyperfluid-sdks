// this file is @generated
import { extraProperties } from "../json.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";
/** Body of a custom-metrics query. */
export interface CustomMetricsQueryRequest {
  /**
   * A PromQL expression, at most 2000 characters. Every series selector in
   * it is confined, server-side, to this app's own series.
   */
  query: string;
  range: MetricsRange;
}

/** Converts `CustomMetricsQueryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomMetricsQueryRequestSerializer = {
  parse(json: any): CustomMetricsQueryRequest {
    return {
      ...extraProperties(json, ["query", "range"]),
      query: json["query"],
      range: MetricsRangeSerializer.parse(json["range"]),
    };
  },

  serialize(value: CustomMetricsQueryRequest): any {
    return {
      ...extraProperties(value, ["query", "range"]),
      query: value.query,
      range: MetricsRangeSerializer.serialize(value.range),
    };
  },
};
