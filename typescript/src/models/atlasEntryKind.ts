// this file is @generated
import { decodeString } from "../decode.js";

export const AtlasEntryKind = {
  Bookmark: "bookmark",
  Note: "note",
  Progress: "progress",
  Collection: "collection",
  Procedure: "procedure",
} as const;
export type AtlasEntryKind = (typeof AtlasEntryKind)[keyof typeof AtlasEntryKind];

/** Converts `AtlasEntryKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasEntryKindSerializer = {
  parse(json: any, path = "$"): AtlasEntryKind {
    return decodeString(json, path) as AtlasEntryKind;
  },

  serialize(value: AtlasEntryKind | (string & {})): any {
    return value;
  },
};
