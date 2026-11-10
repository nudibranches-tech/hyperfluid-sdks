// this file is @generated
import { decodeString } from "../decode.js";
/** Finding severity, ordered so `>=` means "at least as severe". */
export const Severity = {
  Unknown: "unknown",
  Low: "low",
  Medium: "medium",
  High: "high",
  Critical: "critical",
} as const;
export type Severity = (typeof Severity)[keyof typeof Severity];

/** Converts `Severity` values from (`parse`) and to (`serialize`) their JSON form. */
export const SeveritySerializer = {
  parse(json: any, path = "$"): Severity {
    return decodeString(json, path) as Severity;
  },

  serialize(value: Severity | (string & {})): any {
    return value;
  },
};
