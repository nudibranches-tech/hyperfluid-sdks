// this file is @generated
import { decodeString } from "../decode.js";

export const TestImagePullFailureReason = {
  Auth: "AUTH",
  NotFound: "NOT_FOUND",
  TagNotFound: "TAG_NOT_FOUND",
  Network: "NETWORK",
  Protocol: "PROTOCOL",
} as const;
export type TestImagePullFailureReason =
  (typeof TestImagePullFailureReason)[keyof typeof TestImagePullFailureReason];

/** Converts `TestImagePullFailureReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImagePullFailureReasonSerializer = {
  parse(json: any, path = "$"): TestImagePullFailureReason {
    return decodeString(json, path) as TestImagePullFailureReason;
  },

  serialize(value: TestImagePullFailureReason | (string & {})): any {
    return value;
  },
};
