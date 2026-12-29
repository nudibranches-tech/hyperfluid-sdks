// this file is @generated
import { decodeString } from "../decode.js";
/** Grouping dimension for `GET .../bifrost/top`. */
export const TopDimension = {
  Table: "table",
  Principal: "principal",
  Protocol: "protocol",
  Tier: "tier",
} as const;
export type TopDimension = (typeof TopDimension)[keyof typeof TopDimension];

/** Converts `TopDimension` values from (`parse`) and to (`serialize`) their JSON form. */
export const TopDimensionSerializer = {
  parse(json: any, path = "$"): TopDimension {
    return decodeString(json, path) as TopDimension;
  },

  serialize(value: TopDimension | (string & {})): any {
    return value;
  },
};
