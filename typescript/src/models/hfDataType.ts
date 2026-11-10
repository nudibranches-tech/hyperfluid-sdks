// this file is @generated
import { decodeString } from "../decode.js";

export const HfDataType = {
  Int: "Int",
  String: "String",
  Float: "Float",
  Double: "Double",
  Boolean: "Boolean",
  Date: "Date",
  Timestamp: "Timestamp",
  StringArray: "StringArray",
} as const;
export type HfDataType = (typeof HfDataType)[keyof typeof HfDataType];

/** Converts `HfDataType` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfDataTypeSerializer = {
  parse(json: any, path = "$"): HfDataType {
    return decodeString(json, path) as HfDataType;
  },

  serialize(value: HfDataType | (string & {})): any {
    return value;
  },
};
