// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How much a table's layout is costing, worst finding first.
 *
 * `Unknown` is not a middle ground and not a failure — it is the honest answer
 * for a table whose metadata could not be read. It must never be collapsed
 * into `Healthy`: "we could not measure this" and "this is fine" are different
 * claims, and only one of them is safe to act on.
 */
export const TableHealthSeverity = {
  Unknown: "unknown",
  Healthy: "healthy",
  Warning: "warning",
  Critical: "critical",
} as const;
export type TableHealthSeverity =
  (typeof TableHealthSeverity)[keyof typeof TableHealthSeverity];

/** Converts `TableHealthSeverity` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableHealthSeveritySerializer = {
  parse(json: any, path = "$"): TableHealthSeverity {
    return decodeString(json, path) as TableHealthSeverity;
  },

  serialize(value: TableHealthSeverity | (string & {})): any {
    return value;
  },
};
