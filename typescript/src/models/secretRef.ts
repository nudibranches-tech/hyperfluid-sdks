// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A Passe-Partout secret, addressed the way the secret store addresses one:
 * `organizations/{organization_id}/{secret_id}`.
 */
export interface SecretRef {
  organizationId: string;
  secretId: string;
}

/** Converts `SecretRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretRefSerializer = {
  parse(json: any, path = "$"): SecretRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["organization_id", "secret_id"]),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      secretId: decodeString(json["secret_id"], path, "secret_id"),
    };
  },

  serialize(value: SecretRef): any {
    return {
      ...extraProperties(value, ["organizationId", "secretId"]),
      organization_id: value.organizationId,
      secret_id: value.secretId,
    };
  },
};
