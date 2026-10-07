// this file is @generated

export const TestImagePullFailureReason = {
  Auth: "AUTH",
  NotFound: "NOT_FOUND",
  TagNotFound: "TAG_NOT_FOUND",
  Network: "NETWORK",
  Protocol: "PROTOCOL",
} as const;
export type TestImagePullFailureReason =
  | (typeof TestImagePullFailureReason)[keyof typeof TestImagePullFailureReason]
  | (string & {});

/** Converts `TestImagePullFailureReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImagePullFailureReasonSerializer = {
  parse(json: any): TestImagePullFailureReason {
    return json;
  },

  serialize(value: TestImagePullFailureReason): any {
    return value;
  },
};
