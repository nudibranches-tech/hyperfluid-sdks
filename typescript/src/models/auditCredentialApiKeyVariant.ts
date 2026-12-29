// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The `api_keys` row, never the key. */
export interface AuditCredentialApiKeyVariant {
  id: string;
  type: "api_key";
}

/** Converts `AuditCredentialApiKeyVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditCredentialApiKeyVariantSerializer = {
  parse(json: any, path = "$"): AuditCredentialApiKeyVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "type"]),
      id: decodeString(json["id"], path, "id"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "api_key")
          : "api_key",
    };
  },

  serialize(value: AuditCredentialApiKeyVariant): any {
    return {
      ...extraProperties(value, ["id", "type"]),
      id: value.id,
      type: value.type ?? "api_key",
    };
  },
};
