// this file is @generated
import { decodeString } from "../decode.js";
/** The five-step scale of `report-schema.json`, ordered. */
export const RedTeamSeverity = {
  Informational: "informational",
  Low: "low",
  Medium: "medium",
  High: "high",
  Critical: "critical",
} as const;
export type RedTeamSeverity = (typeof RedTeamSeverity)[keyof typeof RedTeamSeverity];

/** Converts `RedTeamSeverity` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamSeveritySerializer = {
  parse(json: any, path = "$"): RedTeamSeverity {
    return decodeString(json, path) as RedTeamSeverity;
  },

  serialize(value: RedTeamSeverity | (string & {})): any {
    return value;
  },
};
