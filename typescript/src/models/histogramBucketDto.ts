// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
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
  parse(json: any, path = "$"): HistogramBucketDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["count", "ts"]),
      count: decodeInteger(json["count"], path, "count"),
      ts: decodeInteger(json["ts"], path, "ts"),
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
