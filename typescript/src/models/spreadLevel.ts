// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How strict spread is on this platform (D12). One setting for the whole
 * platform (chart `placement.spread`); the wire form is the variant name.
 */
export const SpreadLevel = {
  BestEffort: "BestEffort",
  Required: "Required",
} as const;
export type SpreadLevel = (typeof SpreadLevel)[keyof typeof SpreadLevel];

/** Converts `SpreadLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpreadLevelSerializer = {
  parse(json: any, path = "$"): SpreadLevel {
    return decodeString(json, path) as SpreadLevel;
  },

  serialize(value: SpreadLevel | (string & {})): any {
    return value;
  },
};
