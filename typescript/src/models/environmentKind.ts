// this file is @generated
import { decodeString } from "../decode.js";

export const EnvironmentKind = {
  Staging: "staging",
  Production: "production",
} as const;
export type EnvironmentKind = (typeof EnvironmentKind)[keyof typeof EnvironmentKind];

/** Converts `EnvironmentKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentKindSerializer = {
  parse(json: any, path = "$"): EnvironmentKind {
    return decodeString(json, path) as EnvironmentKind;
  },

  serialize(value: EnvironmentKind | (string & {})): any {
    return value;
  },
};
