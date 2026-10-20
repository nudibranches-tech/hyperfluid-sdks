// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): CustomMetricsQueryRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["query", "range"]),
      query: decodeString(json["query"], path, "query"),
      range: MetricsRangeSerializer.parse(json["range"], decodePath(path, "range")),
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
