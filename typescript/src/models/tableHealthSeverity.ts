// this file is @generated
import { decodeString } from "../decode.js";
/** How much a table's layout is costing, worst finding first. */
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
