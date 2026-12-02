// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdSourceKind = {
  Git: "git",
  Helm: "helm",
  Oci: "oci",
} as const;
export type ArgocdSourceKind = (typeof ArgocdSourceKind)[keyof typeof ArgocdSourceKind];

/** Converts `ArgocdSourceKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdSourceKindSerializer = {
  parse(json: any, path = "$"): ArgocdSourceKind {
    return decodeString(json, path) as ArgocdSourceKind;
  },

  serialize(value: ArgocdSourceKind | (string & {})): any {
    return value;
  },
};
