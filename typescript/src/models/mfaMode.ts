// this file is @generated
import { decodeString } from "../decode.js";

export const MfaMode = {
  Off: "Off",
  Optional: "Optional",
  Required: "Required",
} as const;
export type MfaMode = (typeof MfaMode)[keyof typeof MfaMode];

/** Converts `MfaMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const MfaModeSerializer = {
  parse(json: any, path = "$"): MfaMode {
    return decodeString(json, path) as MfaMode;
  },

  serialize(value: MfaMode | (string & {})): any {
    return value;
  },
};
