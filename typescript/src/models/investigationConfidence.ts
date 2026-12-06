// this file is @generated
import { decodeString } from "../decode.js";
/** How sure the agent is of the cause it found. */
export const InvestigationConfidence = {
  High: "high",
  Medium: "medium",
  Low: "low",
} as const;
export type InvestigationConfidence =
  (typeof InvestigationConfidence)[keyof typeof InvestigationConfidence];

/** Converts `InvestigationConfidence` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvestigationConfidenceSerializer = {
  parse(json: any, path = "$"): InvestigationConfidence {
    return decodeString(json, path) as InvestigationConfidence;
  },

  serialize(value: InvestigationConfidence | (string & {})): any {
    return value;
  },
};
