// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";
/** Body of a custom-metrics query. */
export interface CustomMetricsQueryRequest {
  /** Start of an explicit window, RFC 3339. Given with `to`. */
  from?: Date | null | undefined;
  /**
   * A PromQL expression, at most 2000 characters. Every series selector in
   * it is confined, server-side, to this app's own series.
   */
  query: string;
  range?: MetricsRange | null | undefined;
  /**
   * End of an explicit window, RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 30 days, at least one step) and echoed.
   */
  to?: Date | null | undefined;
}

/** Converts `CustomMetricsQueryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomMetricsQueryRequestSerializer = {
  parse(json: any, path = "$"): CustomMetricsQueryRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "query", "range", "to"]),
      from:
        json["from"] != null ? decodeDateTime(json["from"], path, "from") : json["from"],
      query: decodeString(json["query"], path, "query"),
      range:
        json["range"] != null
          ? MetricsRangeSerializer.parse(json["range"], decodePath(path, "range"))
          : json["range"],
      to: json["to"] != null ? decodeDateTime(json["to"], path, "to") : json["to"],
    };
  },

  serialize(value: CustomMetricsQueryRequest): any {
    return {
      ...extraProperties(value, ["from", "query", "range", "to"]),
      from: value.from,
      query: value.query,
      range:
        value.range != null ? MetricsRangeSerializer.serialize(value.range) : value.range,
      to: value.to,
    };
  },
};
