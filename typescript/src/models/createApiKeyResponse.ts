// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodeString } from "../decode.js";

export interface CreateApiKeyResponse {
  createdAt: Date;
  /** The data tags bound to the key (ADR-0098). */
  dataTags?: string[] | undefined;
  expiresAt?: Date | null | undefined;
  id: string;
  key: string;
  keyPrefix: string;
  name: string;
  scopes: string[];
}

/** Converts `CreateApiKeyResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateApiKeyResponseSerializer = {
  parse(json: any, path = "$"): CreateApiKeyResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "data_tags",
        "expires_at",
        "id",
        "key",
        "key_prefix",
        "name",
        "scopes",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataTags:
        json["data_tags"] != null
          ? decodeList(
              json["data_tags"],
              path,
              "data_tags",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      id: decodeString(json["id"], path, "id"),
      key: decodeString(json["key"], path, "key"),
      keyPrefix: decodeString(json["key_prefix"], path, "key_prefix"),
      name: decodeString(json["name"], path, "name"),
      scopes: decodeList(
        json["scopes"],
        path,
        "scopes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: CreateApiKeyResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "dataTags",
        "expiresAt",
        "id",
        "key",
        "keyPrefix",
        "name",
        "scopes",
      ]),
      created_at: value.createdAt,
      data_tags: value.dataTags,
      expires_at: value.expiresAt,
      id: value.id,
      key: value.key,
      key_prefix: value.keyPrefix,
      name: value.name,
      scopes: value.scopes,
    };
  },
};
