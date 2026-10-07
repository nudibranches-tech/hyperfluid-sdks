// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface CreateApiKeyResponse {
  createdAt: Date;
  expiresAt?: Date | null | undefined;
  id: string;
  key: string;
  keyPrefix: string;
  name: string;
  scopes: string[];
}

/** Converts `CreateApiKeyResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateApiKeyResponseSerializer = {
  parse(json: any): CreateApiKeyResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "expires_at",
        "id",
        "key",
        "key_prefix",
        "name",
        "scopes",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      expiresAt:
        json["expires_at"] != null
          ? parseDateTime(json["expires_at"])
          : json["expires_at"],
      id: json["id"],
      key: json["key"],
      keyPrefix: json["key_prefix"],
      name: json["name"],
      scopes: json["scopes"],
    };
  },

  serialize(value: CreateApiKeyResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "expiresAt",
        "id",
        "key",
        "keyPrefix",
        "name",
        "scopes",
      ]),
      created_at: value.createdAt,
      expires_at: value.expiresAt,
      id: value.id,
      key: value.key,
      key_prefix: value.keyPrefix,
      name: value.name,
      scopes: value.scopes,
    };
  },
};
