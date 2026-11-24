// this file is @generated
import { decodeString } from "../decode.js";

export const RedTeamTriageState = {
  Open: "open",
  AcceptedRisk: "accepted_risk",
  Fixed: "fixed",
  FalsePositive: "false_positive",
} as const;
export type RedTeamTriageState =
  (typeof RedTeamTriageState)[keyof typeof RedTeamTriageState];

/** Converts `RedTeamTriageState` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamTriageStateSerializer = {
  parse(json: any, path = "$"): RedTeamTriageState {
    return decodeString(json, path) as RedTeamTriageState;
  },

  serialize(value: RedTeamTriageState | (string & {})): any {
    return value;
  },
};
