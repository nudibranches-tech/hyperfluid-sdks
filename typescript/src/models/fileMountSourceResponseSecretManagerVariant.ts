// this file is @generated
import { extraProperties } from "../json.js";
/** Content comes from a platform secret manager entry. */
export interface FileMountSourceResponseSecretManagerVariant {
  /** Name of the secret in the control-plane secret store. */
  secretName: string;
  type: "SecretManager";
}

/** Converts `FileMountSourceResponseSecretManagerVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileMountSourceResponseSecretManagerVariantSerializer = {
  parse(json: any): FileMountSourceResponseSecretManagerVariant {
    return {
      ...extraProperties(json, ["secret_name", "type"]),
      secretName: json["secret_name"],
      type: json["type"] ?? "SecretManager",
    };
  },

  serialize(value: FileMountSourceResponseSecretManagerVariant): any {
    return {
      ...extraProperties(value, ["secretName", "type"]),
      secret_name: value.secretName,
      type: value.type ?? "SecretManager",
    };
  },
};
