// this file is @generated
import { decodeString } from "../decode.js";

export const TestOciLoginVerdict = {
  Authenticated: "AUTHENTICATED",
  AnonymousAccepted: "ANONYMOUS_ACCEPTED",
} as const;
export type TestOciLoginVerdict =
  (typeof TestOciLoginVerdict)[keyof typeof TestOciLoginVerdict];

/** Converts `TestOciLoginVerdict` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestOciLoginVerdictSerializer = {
  parse(json: any, path = "$"): TestOciLoginVerdict {
    return decodeString(json, path) as TestOciLoginVerdict;
  },

  serialize(value: TestOciLoginVerdict | (string & {})): any {
    return value;
  },
};
