// this file is @generated
import { decodeString } from "../decode.js";

export const ScopeKind = {
  Organization: "organization",
  Environments: "environments",
} as const;
export type ScopeKind = (typeof ScopeKind)[keyof typeof ScopeKind];

/** Converts `ScopeKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScopeKindSerializer = {
  parse(json: any, path = "$"): ScopeKind {
    return decodeString(json, path) as ScopeKind;
  },

  serialize(value: ScopeKind | (string & {})): any {
    return value;
  },
};
