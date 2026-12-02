// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdGeneratorKind = {
  ApplicationSet: "application_set",
  AppOfApps: "app_of_apps",
} as const;
export type ArgocdGeneratorKind =
  (typeof ArgocdGeneratorKind)[keyof typeof ArgocdGeneratorKind];

/** Converts `ArgocdGeneratorKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdGeneratorKindSerializer = {
  parse(json: any, path = "$"): ArgocdGeneratorKind {
    return decodeString(json, path) as ArgocdGeneratorKind;
  },

  serialize(value: ArgocdGeneratorKind | (string & {})): any {
    return value;
  },
};
