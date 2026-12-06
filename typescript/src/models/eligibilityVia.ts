// this file is @generated
import { decodeString } from "../decode.js";

export const EligibilityVia = {
  Role: "role",
  Group: "group",
  Direct: "direct",
} as const;
export type EligibilityVia = (typeof EligibilityVia)[keyof typeof EligibilityVia];

/** Converts `EligibilityVia` values from (`parse`) and to (`serialize`) their JSON form. */
export const EligibilityViaSerializer = {
  parse(json: any, path = "$"): EligibilityVia {
    return decodeString(json, path) as EligibilityVia;
  },

  serialize(value: EligibilityVia | (string & {})): any {
    return value;
  },
};
