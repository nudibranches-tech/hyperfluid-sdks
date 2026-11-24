// this file is @generated
import { decodeString } from "../decode.js";

export const Confidence = {
  Low: "low",
  Medium: "medium",
  High: "high",
} as const;
export type Confidence = (typeof Confidence)[keyof typeof Confidence];

/** Converts `Confidence` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfidenceSerializer = {
  parse(json: any, path = "$"): Confidence {
    return decodeString(json, path) as Confidence;
  },

  serialize(value: Confidence | (string & {})): any {
    return value;
  },
};
