// this file is @generated
import { decodeString } from "../decode.js";
/** Where a bucket's settings stand on its backend. */
export const ConfigAppliedState = {
  Applied: "applied",
  Pending: "pending",
  Refused: "refused",
} as const;
export type ConfigAppliedState =
  (typeof ConfigAppliedState)[keyof typeof ConfigAppliedState];

/** Converts `ConfigAppliedState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfigAppliedStateSerializer = {
  parse(json: any, path = "$"): ConfigAppliedState {
    return decodeString(json, path) as ConfigAppliedState;
  },

  serialize(value: ConfigAppliedState | (string & {})): any {
    return value;
  },
};
