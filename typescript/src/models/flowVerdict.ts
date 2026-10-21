// this file is @generated
import { decodeString } from "../decode.js";

export const FlowVerdict = {
  Forwarded: "forwarded",
  Dropped: "dropped",
} as const;
export type FlowVerdict = (typeof FlowVerdict)[keyof typeof FlowVerdict] | (string & {});

/** Converts `FlowVerdict` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlowVerdictSerializer = {
  parse(json: any, path = "$"): FlowVerdict {
    return decodeString(json, path);
  },

  serialize(value: FlowVerdict): any {
    return value;
  },
};
