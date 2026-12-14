// this file is @generated
import { decodeString } from "../decode.js";

export const AssigneeKind = {
  User: "user",
  Group: "group",
  ProductRole: "product_role",
  Ai: "ai",
} as const;
export type AssigneeKind = (typeof AssigneeKind)[keyof typeof AssigneeKind];

/** Converts `AssigneeKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AssigneeKindSerializer = {
  parse(json: any, path = "$"): AssigneeKind {
    return decodeString(json, path) as AssigneeKind;
  },

  serialize(value: AssigneeKind | (string & {})): any {
    return value;
  },
};
