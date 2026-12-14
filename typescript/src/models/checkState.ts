// this file is @generated
import { decodeString } from "../decode.js";

export const CheckState = {
  Described: "described",
  Checked: "checked",
  Failing: "failing",
} as const;
export type CheckState = (typeof CheckState)[keyof typeof CheckState];

/** Converts `CheckState` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckStateSerializer = {
  parse(json: any, path = "$"): CheckState {
    return decodeString(json, path) as CheckState;
  },

  serialize(value: CheckState | (string & {})): any {
    return value;
  },
};
