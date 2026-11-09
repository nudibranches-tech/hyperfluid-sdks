// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SecretScope, SecretScopeSerializer } from "./secretScope.js";
import { type SecretType, SecretTypeSerializer } from "./secretType.js";

export interface SecretMetadataResponse {
  createdAt: Date;
  createdBy: string;
  description?: string | null | undefined;
  id: string;
  name: string;
  /**
   * Set only for user-scoped secrets: the owning principal's oidc sub, which
   * is also the second segment of `name` (`users/<owner_user_id>/<leaf>`).
   */
  ownerUserId?: string | null | undefined;
  scope: SecretScope | (string & {});
  secretPath: string;
  secretType: SecretType | (string & {});
  tags: string[];
  updatedAt: Date;
}

/** Converts `SecretMetadataResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretMetadataResponseSerializer = {
  parse(json: any, path = "$"): SecretMetadataResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "description",
        "id",
        "name",
        "owner_user_id",
        "scope",
        "secret_path",
        "secret_type",
        "tags",
        "updated_at",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      ownerUserId:
        json["owner_user_id"] != null
          ? decodeString(json["owner_user_id"], path, "owner_user_id")
          : json["owner_user_id"],
      scope: SecretScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
      secretPath: decodeString(json["secret_path"], path, "secret_path"),
      secretType: SecretTypeSerializer.parse(
        json["secret_type"],
        decodePath(path, "secret_type")
      ),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: SecretMetadataResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "description",
        "id",
        "name",
        "ownerUserId",
        "scope",
        "secretPath",
        "secretType",
        "tags",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      description: value.description,
      id: value.id,
      name: value.name,
      owner_user_id: value.ownerUserId,
      scope: SecretScopeSerializer.serialize(value.scope),
      secret_path: value.secretPath,
      secret_type: SecretTypeSerializer.serialize(value.secretType),
      tags: value.tags,
      updated_at: value.updatedAt,
    };
  },
};
