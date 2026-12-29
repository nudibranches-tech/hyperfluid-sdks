// this file is @generated
import { decodeString } from "../decode.js";
/** Where a credential is stored. */
export const CredentialLocation = {
  Secret: "secret",
  Env: "env",
  Literal: "literal",
} as const;
export type CredentialLocation =
  (typeof CredentialLocation)[keyof typeof CredentialLocation];

/** Converts `CredentialLocation` values from (`parse`) and to (`serialize`) their JSON form. */
export const CredentialLocationSerializer = {
  parse(json: any, path = "$"): CredentialLocation {
    return decodeString(json, path) as CredentialLocation;
  },

  serialize(value: CredentialLocation | (string & {})): any {
    return value;
  },
};
