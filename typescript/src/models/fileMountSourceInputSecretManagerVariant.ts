// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Reference to a platform secret by name. Resolved at reconcile time and
 * dropped at `mount_path` inside the container.
 */
export interface FileMountSourceInputSecretManagerVariant {
  secretName: string;
  type: "SecretManager";
}

/** Converts `FileMountSourceInputSecretManagerVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileMountSourceInputSecretManagerVariantSerializer = {
  parse(json: any): FileMountSourceInputSecretManagerVariant {
    return {
      ...extraProperties(json, ["secret_name", "type"]),
      secretName: json["secret_name"],
      type: json["type"] ?? "SecretManager",
    };
  },

  serialize(value: FileMountSourceInputSecretManagerVariant): any {
    return {
      ...extraProperties(value, ["secretName", "type"]),
      secret_name: value.secretName,
      type: value.type ?? "SecretManager",
    };
  },
};
