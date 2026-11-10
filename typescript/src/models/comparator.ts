// this file is @generated
import { decodeString } from "../decode.js";
/** Which side of the threshold is the bad side. */
export const Comparator = {
  Gt: "gt",
  Lt: "lt",
} as const;
export type Comparator = (typeof Comparator)[keyof typeof Comparator];

/** Converts `Comparator` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComparatorSerializer = {
  parse(json: any, path = "$"): Comparator {
    return decodeString(json, path) as Comparator;
  },

  serialize(value: Comparator | (string & {})): any {
    return value;
  },
};
