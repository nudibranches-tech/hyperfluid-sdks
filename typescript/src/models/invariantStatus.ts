// this file is @generated
import { decodeString } from "../decode.js";

export const InvariantStatus = {
  Pass: "pass",
  Fail: "fail",
  Pending: "pending",
  Skipped: "skipped",
} as const;
export type InvariantStatus = (typeof InvariantStatus)[keyof typeof InvariantStatus];

/** Converts `InvariantStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvariantStatusSerializer = {
  parse(json: any, path = "$"): InvariantStatus {
    return decodeString(json, path) as InvariantStatus;
  },

  serialize(value: InvariantStatus | (string & {})): any {
    return value;
  },
};
