// this file is @generated
import { decodeString } from "../decode.js";

export const DiffLineKind = {
  Context: "context",
  Added: "added",
  Removed: "removed",
} as const;
export type DiffLineKind = (typeof DiffLineKind)[keyof typeof DiffLineKind];

/** Converts `DiffLineKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const DiffLineKindSerializer = {
  parse(json: any, path = "$"): DiffLineKind {
    return decodeString(json, path) as DiffLineKind;
  },

  serialize(value: DiffLineKind | (string & {})): any {
    return value;
  },
};
