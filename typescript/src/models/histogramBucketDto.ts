// this file is @generated
import { extraProperties } from "../json.js";
/**
 * A single volume-histogram bucket — a line count for one fixed time bucket.
 * Powers the logs explorer's volume-over-time bar chart above the entries
 * (ADR-0020). Unlike the sources facet, the histogram DOES reflect the active
 * search/level/pod/container filters and the query window.
 */
export interface HistogramBucketDto {
  /** Number of matching log lines in this bucket. */
  count: number;
  /** Bucket start (unix epoch seconds). */
  ts: number;
}

/** Converts `HistogramBucketDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const HistogramBucketDtoSerializer = {
  parse(json: any): HistogramBucketDto {
    return {
      ...extraProperties(json, ["count", "ts"]),
      count: json["count"],
      ts: json["ts"],
    };
  },

  serialize(value: HistogramBucketDto): any {
    return {
      ...extraProperties(value, ["count", "ts"]),
      count: value.count,
      ts: value.ts,
    };
  },
};
