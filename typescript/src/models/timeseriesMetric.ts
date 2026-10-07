// this file is @generated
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
  parse(json: any): TimeseriesMetric {
    return json;
  },

  serialize(value: TimeseriesMetric): any {
    return value;
  },
};
