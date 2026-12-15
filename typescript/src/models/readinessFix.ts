// this file is @generated
import { decodeString } from "../decode.js";
/** Where what is missing gets fixed, for the person who may. */
export const ReadinessFix = {
  Settings: "settings",
  SourceControl: "source_control",
} as const;
export type ReadinessFix = (typeof ReadinessFix)[keyof typeof ReadinessFix];

/** Converts `ReadinessFix` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReadinessFixSerializer = {
  parse(json: any, path = "$"): ReadinessFix {
    return decodeString(json, path) as ReadinessFix;
  },

  serialize(value: ReadinessFix | (string & {})): any {
    return value;
  },
};
