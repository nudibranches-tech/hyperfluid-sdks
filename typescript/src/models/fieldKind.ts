// this file is @generated
import { decodeString } from "../decode.js";

export const FieldKind = {
  String: "string",
  Text: "text",
  Integer: "integer",
  Number: "number",
  Boolean: "boolean",
  Date: "date",
  Datetime: "datetime",
  Enum: "enum",
  Ref: "ref",
} as const;
export type FieldKind = (typeof FieldKind)[keyof typeof FieldKind];

/** Converts `FieldKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const FieldKindSerializer = {
  parse(json: any, path = "$"): FieldKind {
    return decodeString(json, path) as FieldKind;
  },

  serialize(value: FieldKind | (string & {})): any {
    return value;
  },
};
