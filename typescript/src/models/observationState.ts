// this file is @generated
import { decodeString } from "../decode.js";

export const ObservationState = {
  None: "none",
  Matches: "matches",
  Drift: "drift",
  Missing: "missing",
  Unreadable: "unreadable",
} as const;
export type ObservationState = (typeof ObservationState)[keyof typeof ObservationState];

/** Converts `ObservationState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObservationStateSerializer = {
  parse(json: any, path = "$"): ObservationState {
    return decodeString(json, path) as ObservationState;
  },

  serialize(value: ObservationState | (string & {})): any {
    return value;
  },
};
