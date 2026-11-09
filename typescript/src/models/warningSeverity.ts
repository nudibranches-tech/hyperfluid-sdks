// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Severity shapes the UI's visual treatment: `danger` is red (Argo/Flux
 * resurrection), `warning` is amber (pipeline resurrection, cascading
 * drops), `info` is blue (child counts, row estimates).
 */
export const WarningSeverity = {
  Info: "info",
  Warning: "warning",
  Danger: "danger",
} as const;
export type WarningSeverity = (typeof WarningSeverity)[keyof typeof WarningSeverity];

/** Converts `WarningSeverity` values from (`parse`) and to (`serialize`) their JSON form. */
export const WarningSeveritySerializer = {
  parse(json: any, path = "$"): WarningSeverity {
    return decodeString(json, path) as WarningSeverity;
  },

  serialize(value: WarningSeverity | (string & {})): any {
    return value;
  },
};
