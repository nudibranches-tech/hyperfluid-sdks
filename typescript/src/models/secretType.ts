// this file is @generated
import { decodeString } from "../decode.js";
/** The type of value stored in the secret. */
export const SecretType = {
  Plaintext: "plaintext",
  Json: "json",
  OciRegistryConfig: "oci_registry_config",
  ScmCredential: "scm_credential",
} as const;
export type SecretType = (typeof SecretType)[keyof typeof SecretType];

/** Converts `SecretType` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretTypeSerializer = {
  parse(json: any, path = "$"): SecretType {
    return decodeString(json, path) as SecretType;
  },

  serialize(value: SecretType | (string & {})): any {
    return value;
  },
};
