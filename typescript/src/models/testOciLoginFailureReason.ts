// this file is @generated

export const TestOciLoginFailureReason = {
  Auth: "AUTH",
  Network: "NETWORK",
  Protocol: "PROTOCOL",
} as const;
export type TestOciLoginFailureReason =
  | (typeof TestOciLoginFailureReason)[keyof typeof TestOciLoginFailureReason]
  | (string & {});

/** Converts `TestOciLoginFailureReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestOciLoginFailureReasonSerializer = {
  parse(json: any): TestOciLoginFailureReason {
    return json;
  },

  serialize(value: TestOciLoginFailureReason): any {
    return value;
  },
};
