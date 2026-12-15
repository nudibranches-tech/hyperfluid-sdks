// this file is @generated
import { decodeString } from "../decode.js";

export const PartKind = {
  Service: "service",
  Job: "job",
  Web: "web",
  Database: "database",
} as const;
export type PartKind = (typeof PartKind)[keyof typeof PartKind];

/** Converts `PartKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const PartKindSerializer = {
  parse(json: any, path = "$"): PartKind {
    return decodeString(json, path) as PartKind;
  },

  serialize(value: PartKind | (string & {})): any {
    return value;
  },
};
