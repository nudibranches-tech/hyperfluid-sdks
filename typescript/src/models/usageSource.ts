// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which store backs a consumption read.
 *
 * `Realtime` computes the window live from VictoriaMetrics (`increase()` over
 * the gateway counters — fresh to the last scrape, bounded by vmsingle's 30d
 * retention). `History` reads the durable Postgres rollup (≤1h latency,
 * survives TSDB eviction) — the accounting source the PDF report is pinned to.
 */
export const UsageSource = {
  Realtime: "realtime",
  History: "history",
} as const;
export type UsageSource = (typeof UsageSource)[keyof typeof UsageSource];

/** Converts `UsageSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const UsageSourceSerializer = {
  parse(json: any, path = "$"): UsageSource {
    return decodeString(json, path) as UsageSource;
  },

  serialize(value: UsageSource | (string & {})): any {
    return value;
  },
};
