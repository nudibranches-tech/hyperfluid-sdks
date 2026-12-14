// this file is @generated
import { decodeString } from "../decode.js";

export const NodeKind = {
  Group: "group",
  Product: "product",
  Part: "part",
} as const;
export type NodeKind = (typeof NodeKind)[keyof typeof NodeKind];

/** Converts `NodeKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const NodeKindSerializer = {
  parse(json: any, path = "$"): NodeKind {
    return decodeString(json, path) as NodeKind;
  },

  serialize(value: NodeKind | (string & {})): any {
    return value;
  },
};
