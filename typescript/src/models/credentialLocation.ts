// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Where a credential a detail row describes actually lives — the three forms
 * `hf_lib_domain_pipeline::models::api_key::ApiKey` can take in the document.
 */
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
