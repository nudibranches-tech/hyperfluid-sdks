// this file is @generated
import { decodeString } from "../decode.js";
/** Time range selector for metrics and logs queries. */
export const MetricsRange = {
  Value5m: "5m",
  Value15m: "15m",
  Value30m: "30m",
  Value1h: "1h",
  Value6h: "6h",
  Value24h: "24h",
  Value7d: "7d",
  Value30d: "30d",
} as const;
export type MetricsRange = (typeof MetricsRange)[keyof typeof MetricsRange];

/** Converts `MetricsRange` values from (`parse`) and to (`serialize`) their JSON form. */
export const MetricsRangeSerializer = {
  parse(json: any, path = "$"): MetricsRange {
    return decodeString(json, path) as MetricsRange;
  },

  serialize(value: MetricsRange | (string & {})): any {
    return value;
  },
};
