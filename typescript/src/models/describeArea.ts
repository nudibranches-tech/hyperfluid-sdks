// this file is @generated
import { decodeString } from "../decode.js";
/** What a proposal describes, as the Change's Spec tab filters it (`?describe=<area>`). */
export const DescribeArea = {
  Parts: "parts",
  Data: "data",
  Interfaces: "interfaces",
  Decisions: "decisions",
  Screens: "screens",
  Roles: "roles",
  Terms: "terms",
  Rules: "rules",
} as const;
export type DescribeArea = (typeof DescribeArea)[keyof typeof DescribeArea];

/** Converts `DescribeArea` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeAreaSerializer = {
  parse(json: any, path = "$"): DescribeArea {
    return decodeString(json, path) as DescribeArea;
  },

  serialize(value: DescribeArea | (string & {})): any {
    return value;
  },
};
