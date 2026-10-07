// this file is @generated

export const TestOciLoginVerdict = {
  Authenticated: "AUTHENTICATED",
  AnonymousAccepted: "ANONYMOUS_ACCEPTED",
} as const;
export type TestOciLoginVerdict =
  | (typeof TestOciLoginVerdict)[keyof typeof TestOciLoginVerdict]
  | (string & {});

/** Converts `TestOciLoginVerdict` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestOciLoginVerdictSerializer = {
  parse(json: any): TestOciLoginVerdict {
    return json;
  },

  serialize(value: TestOciLoginVerdict): any {
    return value;
  },
};
