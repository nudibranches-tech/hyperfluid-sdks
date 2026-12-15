// this file is @generated
import { decodeString } from "../decode.js";

export const LinkKind = {
  Serves: "serves",
  StoresIn: "stores_in",
  Uses: "uses",
  Provides: "provides",
} as const;
export type LinkKind = (typeof LinkKind)[keyof typeof LinkKind];

/** Converts `LinkKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const LinkKindSerializer = {
  parse(json: any, path = "$"): LinkKind {
    return decodeString(json, path) as LinkKind;
  },

  serialize(value: LinkKind | (string & {})): any {
    return value;
  },
};
