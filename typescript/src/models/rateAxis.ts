// this file is @generated
import { decodeString } from "../decode.js";
/**
 * One of the two rate axes of a key: requests per minute or tokens per
 * minute. A request for a higher limit names exactly one.
 */
export const RateAxis = {
  Rpm: "rpm",
  Tpm: "tpm",
} as const;
export type RateAxis = (typeof RateAxis)[keyof typeof RateAxis];

/** Converts `RateAxis` values from (`parse`) and to (`serialize`) their JSON form. */
export const RateAxisSerializer = {
  parse(json: any, path = "$"): RateAxis {
    return decodeString(json, path) as RateAxis;
  },

  serialize(value: RateAxis | (string & {})): any {
    return value;
  },
};
