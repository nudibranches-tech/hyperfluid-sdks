// this file is @generated
/** The type of value stored in the secret. */
export const SecretType = {
  Plaintext: "plaintext",
  Json: "json",
  OciRegistryConfig: "oci_registry_config",
  ScmCredential: "scm_credential",
} as const;
export type SecretType = (typeof SecretType)[keyof typeof SecretType] | (string & {});

/** Converts `SecretType` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretTypeSerializer = {
  parse(json: any): SecretType {
    return json;
  },

  serialize(value: SecretType): any {
    return value;
  },
};
