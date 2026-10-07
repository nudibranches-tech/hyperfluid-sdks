// this file is @generated
import { extraProperties } from "../json.js";
import { type SecretScope, SecretScopeSerializer } from "./secretScope.js";
import { type SecretType, SecretTypeSerializer } from "./secretType.js";

export interface CreateSecretRequestBody {
  description?: string | null | undefined;
  /**
   * Hierarchical name, `/`-separated (`prod/db`). Max 255 characters and 10
   * segments of at least 3 characters each.
   *
   * With `scope: user` this is a **leaf**: the stored name becomes
   * `users/<your oidc sub>/<name>`, so the budget left for it is 212
   * characters and 8 segments. `users` is a reserved top-level segment and is
   * refused in either scope. Every response echoes the full stored name.
   */
  name: string;
  scope?: SecretScope | null | undefined;
  secretType: SecretType;
  tags?: string[] | undefined;
  value: unknown;
}

/** Converts `CreateSecretRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSecretRequestBodySerializer = {
  parse(json: any): CreateSecretRequestBody {
    return {
      ...extraProperties(json, [
        "description",
        "name",
        "scope",
        "secret_type",
        "tags",
        "value",
      ]),
      description: json["description"],
      name: json["name"],
      scope:
        json["scope"] != null
          ? SecretScopeSerializer.parse(json["scope"])
          : json["scope"],
      secretType: SecretTypeSerializer.parse(json["secret_type"]),
      tags: json["tags"],
      value: json["value"],
    };
  },

  serialize(value: CreateSecretRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "name",
        "scope",
        "secretType",
        "tags",
        "value",
      ]),
      description: value.description,
      name: value.name,
      scope:
        value.scope != null ? SecretScopeSerializer.serialize(value.scope) : value.scope,
      secret_type: SecretTypeSerializer.serialize(value.secretType),
      tags: value.tags,
      value: value.value,
    };
  },
};
