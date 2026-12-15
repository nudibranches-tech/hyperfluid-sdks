// this file is @generated
import { decodeString } from "../decode.js";
/** The invariants of the Plan: what a machine checks, and nothing else. */
export const InvariantId = {
  I1: "I1",
  I2: "I2",
  I3: "I3",
  I5: "I5",
  I6: "I6",
  I7: "I7",
  I8: "I8",
  I9: "I9",
} as const;
export type InvariantId = (typeof InvariantId)[keyof typeof InvariantId];

/** Converts `InvariantId` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvariantIdSerializer = {
  parse(json: any, path = "$"): InvariantId {
    return decodeString(json, path) as InvariantId;
  },

  serialize(value: InvariantId | (string & {})): any {
    return value;
  },
};
