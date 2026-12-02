// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdVersionWarning = {
  IgnoreApplicationDifferencesBroken: "ignore_application_differences_broken",
} as const;
export type ArgocdVersionWarning =
  (typeof ArgocdVersionWarning)[keyof typeof ArgocdVersionWarning];

/** Converts `ArgocdVersionWarning` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdVersionWarningSerializer = {
  parse(json: any, path = "$"): ArgocdVersionWarning {
    return decodeString(json, path) as ArgocdVersionWarning;
  },

  serialize(value: ArgocdVersionWarning | (string & {})): any {
    return value;
  },
};
