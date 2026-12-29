// this file is @generated
import { decodeString } from "../decode.js";
/** Which moment of a call a record describes. */
export const AuditPhase = {
  Intent: "intent",
  Outcome: "outcome",
  Refusal: "refusal",
} as const;
export type AuditPhase = (typeof AuditPhase)[keyof typeof AuditPhase];

/** Converts `AuditPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditPhaseSerializer = {
  parse(json: any, path = "$"): AuditPhase {
    return decodeString(json, path) as AuditPhase;
  },

  serialize(value: AuditPhase | (string & {})): any {
    return value;
  },
};
