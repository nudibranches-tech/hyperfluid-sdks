// this file is @generated
import { decodeString } from "../decode.js";

export const StartFrom = {
  Current: "current",
  Assist: "assist",
} as const;
export type StartFrom = (typeof StartFrom)[keyof typeof StartFrom];

/** Converts `StartFrom` values from (`parse`) and to (`serialize`) their JSON form. */
export const StartFromSerializer = {
  parse(json: any, path = "$"): StartFrom {
    return decodeString(json, path) as StartFrom;
  },

  serialize(value: StartFrom | (string & {})): any {
    return value;
  },
};
