// this file is @generated
import { decodeString } from "../decode.js";
/**
 * `Off` restricts nothing; `Audit` blocks nothing and reports what would be
 * dropped; `Enforced` closes everything outside the cluster except resolved rules.
 */
export const EgressMode = {
  Off: "Off",
  Audit: "Audit",
  Enforced: "Enforced",
} as const;
export type EgressMode = (typeof EgressMode)[keyof typeof EgressMode];

/** Converts `EgressMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressModeSerializer = {
  parse(json: any, path = "$"): EgressMode {
    return decodeString(json, path) as EgressMode;
  },

  serialize(value: EgressMode | (string & {})): any {
    return value;
  },
};
