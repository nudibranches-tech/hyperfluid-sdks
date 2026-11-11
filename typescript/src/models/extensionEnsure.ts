// this file is @generated
import { decodeString } from "../decode.js";
/** Whether a managed extension should exist in the database. */
export const ExtensionEnsure = {
  Present: "present",
  Absent: "absent",
} as const;
export type ExtensionEnsure = (typeof ExtensionEnsure)[keyof typeof ExtensionEnsure];

/** Converts `ExtensionEnsure` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExtensionEnsureSerializer = {
  parse(json: any, path = "$"): ExtensionEnsure {
    return decodeString(json, path) as ExtensionEnsure;
  },

  serialize(value: ExtensionEnsure | (string & {})): any {
    return value;
  },
};
