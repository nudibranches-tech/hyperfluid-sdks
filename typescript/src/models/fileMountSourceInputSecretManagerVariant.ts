// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): FileMountSourceInputSecretManagerVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["secret_name", "type"]),
      secretName: decodeString(json["secret_name"], path, "secret_name"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "SecretManager")
          : "SecretManager",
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
