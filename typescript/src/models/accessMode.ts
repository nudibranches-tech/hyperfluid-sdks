// this file is @generated
import { decodeString } from "../decode.js";
/** How accepting an invitation gives access. */
export const AccessMode = {
  Legacy: "legacy",
  Explicit: "explicit",
} as const;
export type AccessMode = (typeof AccessMode)[keyof typeof AccessMode];

/** Converts `AccessMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessModeSerializer = {
  parse(json: any, path = "$"): AccessMode {
    return decodeString(json, path) as AccessMode;
  },

  serialize(value: AccessMode | (string & {})): any {
    return value;
  },
};
