// this file is @generated
import { decodeString } from "../decode.js";
/** What wrote a triage event. */
export const RedTeamTriageEventKind = {
  Triage: "triage",
  OwnerValidation: "owner_validation",
  Expiry: "expiry",
  Reopen: "reopen",
  VerdictChange: "verdict_change",
} as const;
export type RedTeamTriageEventKind =
  (typeof RedTeamTriageEventKind)[keyof typeof RedTeamTriageEventKind];

/** Converts `RedTeamTriageEventKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamTriageEventKindSerializer = {
  parse(json: any, path = "$"): RedTeamTriageEventKind {
    return decodeString(json, path) as RedTeamTriageEventKind;
  },

  serialize(value: RedTeamTriageEventKind | (string & {})): any {
    return value;
  },
};
