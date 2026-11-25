// this file is @generated
import { decodeString } from "../decode.js";

export const NetworkVerdict = {
  Forwarded: "forwarded",
  Dropped: "dropped",
} as const;
export type NetworkVerdict = (typeof NetworkVerdict)[keyof typeof NetworkVerdict];

/** Converts `NetworkVerdict` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkVerdictSerializer = {
  parse(json: any, path = "$"): NetworkVerdict {
    return decodeString(json, path) as NetworkVerdict;
  },

  serialize(value: NetworkVerdict | (string & {})): any {
    return value;
  },
};
