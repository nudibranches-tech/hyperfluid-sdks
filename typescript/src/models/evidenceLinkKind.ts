// this file is @generated
import { decodeString } from "../decode.js";

export const EvidenceLinkKind = {
  Logs: "logs",
  Metrics: "metrics",
  Deploys: "deploys",
  Status: "status",
} as const;
export type EvidenceLinkKind = (typeof EvidenceLinkKind)[keyof typeof EvidenceLinkKind];

/** Converts `EvidenceLinkKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const EvidenceLinkKindSerializer = {
  parse(json: any, path = "$"): EvidenceLinkKind {
    return decodeString(json, path) as EvidenceLinkKind;
  },

  serialize(value: EvidenceLinkKind | (string & {})): any {
    return value;
  },
};
