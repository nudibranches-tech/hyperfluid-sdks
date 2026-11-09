// this file is @generated
import { decodeString } from "../decode.js";

export const PolicyMode = {
  Audit: "audit",
  Warn: "warn",
  Enforce: "enforce",
} as const;
export type PolicyMode = (typeof PolicyMode)[keyof typeof PolicyMode];

/** Converts `PolicyMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const PolicyModeSerializer = {
  parse(json: any, path = "$"): PolicyMode {
    return decodeString(json, path) as PolicyMode;
  },

  serialize(value: PolicyMode | (string & {})): any {
    return value;
  },
};
