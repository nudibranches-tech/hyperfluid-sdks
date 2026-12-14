// this file is @generated
import { decodeString } from "../decode.js";

export const DecisionStatus = {
  Proposed: "proposed",
  Accepted: "accepted",
  Superseded: "superseded",
} as const;
export type DecisionStatus = (typeof DecisionStatus)[keyof typeof DecisionStatus];

/** Converts `DecisionStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionStatusSerializer = {
  parse(json: any, path = "$"): DecisionStatus {
    return decodeString(json, path) as DecisionStatus;
  },

  serialize(value: DecisionStatus | (string & {})): any {
    return value;
  },
};
