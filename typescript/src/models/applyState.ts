// this file is @generated
import { decodeString } from "../decode.js";

export const ApplyState = {
  Queued: "queued",
  Applied: "applied",
  Bounced: "bounced",
} as const;
export type ApplyState = (typeof ApplyState)[keyof typeof ApplyState];

/** Converts `ApplyState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApplyStateSerializer = {
  parse(json: any, path = "$"): ApplyState {
    return decodeString(json, path) as ApplyState;
  },

  serialize(value: ApplyState | (string & {})): any {
    return value;
  },
};
