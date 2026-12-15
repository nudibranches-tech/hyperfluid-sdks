// this file is @generated
import { decodeString } from "../decode.js";
/** `client` of the mint body. */
export const BluewarpClientKind = {
  Web: "web",
  Native: "native",
} as const;
export type BluewarpClientKind =
  (typeof BluewarpClientKind)[keyof typeof BluewarpClientKind];

/** Converts `BluewarpClientKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const BluewarpClientKindSerializer = {
  parse(json: any, path = "$"): BluewarpClientKind {
    return decodeString(json, path) as BluewarpClientKind;
  },

  serialize(value: BluewarpClientKind | (string & {})): any {
    return value;
  },
};
