// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdOpenRecordKind = {
  Pause: "pause",
  RevisionOverride: "revision_override",
} as const;
export type ArgocdOpenRecordKind =
  (typeof ArgocdOpenRecordKind)[keyof typeof ArgocdOpenRecordKind];

/** Converts `ArgocdOpenRecordKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdOpenRecordKindSerializer = {
  parse(json: any, path = "$"): ArgocdOpenRecordKind {
    return decodeString(json, path) as ArgocdOpenRecordKind;
  },

  serialize(value: ArgocdOpenRecordKind | (string & {})): any {
    return value;
  },
};
