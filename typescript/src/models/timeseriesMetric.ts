// this file is @generated
import { decodeString } from "../decode.js";
/** Which counter `GET .../bifrost/timeseries` buckets over time. */
export const TimeseriesMetric = {
  Queries: "queries",
  Rows: "rows",
  Bytes: "bytes",
} as const;
export type TimeseriesMetric =
  | (typeof TimeseriesMetric)[keyof typeof TimeseriesMetric]
  | (string & {});

/** Converts `TimeseriesMetric` values from (`parse`) and to (`serialize`) their JSON form. */
export const TimeseriesMetricSerializer = {
  parse(json: any, path = "$"): TimeseriesMetric {
    return decodeString(json, path);
  },

  serialize(value: TimeseriesMetric): any {
    return value;
  },
};
