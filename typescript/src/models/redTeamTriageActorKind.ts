// this file is @generated
import { decodeString } from "../decode.js";
/** Who wrote a triage event: a member, a run, or the platform's sweep. */
export const RedTeamTriageActorKind = {
  User: "user",
  ServiceAccount: "service_account",
  Run: "run",
  System: "system",
} as const;
export type RedTeamTriageActorKind =
  (typeof RedTeamTriageActorKind)[keyof typeof RedTeamTriageActorKind];

/** Converts `RedTeamTriageActorKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamTriageActorKindSerializer = {
  parse(json: any, path = "$"): RedTeamTriageActorKind {
    return decodeString(json, path) as RedTeamTriageActorKind;
  },

  serialize(value: RedTeamTriageActorKind | (string & {})): any {
    return value;
  },
};
