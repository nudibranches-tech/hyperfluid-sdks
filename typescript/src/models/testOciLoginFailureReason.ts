// this file is @generated
import { decodeString } from "../decode.js";

export const TestOciLoginFailureReason = {
  Auth: "AUTH",
  Network: "NETWORK",
  Protocol: "PROTOCOL",
} as const;
export type TestOciLoginFailureReason =
  (typeof TestOciLoginFailureReason)[keyof typeof TestOciLoginFailureReason];

/** Converts `TestOciLoginFailureReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestOciLoginFailureReasonSerializer = {
  parse(json: any, path = "$"): TestOciLoginFailureReason {
    return decodeString(json, path) as TestOciLoginFailureReason;
  },

  serialize(value: TestOciLoginFailureReason | (string & {})): any {
    return value;
  },
};
