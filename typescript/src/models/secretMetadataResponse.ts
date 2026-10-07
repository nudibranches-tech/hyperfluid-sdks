// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  scope: SecretScope;
  secretPath: string;
  secretType: SecretType;
  tags: string[];
  updatedAt: Date;
}

/** Converts `SecretMetadataResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretMetadataResponseSerializer = {
  parse(json: any): SecretMetadataResponse {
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
      createdAt: parseDateTime(json["created_at"]),
      createdBy: json["created_by"],
      description: json["description"],
      id: json["id"],
      name: json["name"],
      ownerUserId: json["owner_user_id"],
      scope: SecretScopeSerializer.parse(json["scope"]),
      secretPath: json["secret_path"],
      secretType: SecretTypeSerializer.parse(json["secret_type"]),
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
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
