// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  /**
   * The value itself, in the shape `secret_type` calls for: a JSON string
   * for `plaintext`, any JSON document for `json`, `{auths: {<registry>:
   * {username, password, auth}}}` for `oci_registry_config`, and `{provider,
   * token, username?, base_url?}` for `scm_credential`. A value of another
   * shape is refused with a `400`. Not the `{type, value}` object the value
   * endpoint answers with: that form is still accepted for `plaintext` and
   * `json`, for clients written against it, and stored as the bare value.
   */
  value: unknown;
}

/** Converts `CreateSecretRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSecretRequestBodySerializer = {
  parse(json: any, path = "$"): CreateSecretRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "name",
        "scope",
        "secret_type",
        "tags",
        "value",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
      scope:
        json["scope"] != null
          ? SecretScopeSerializer.parse(json["scope"], decodePath(path, "scope"))
          : json["scope"],
      secretType: SecretTypeSerializer.parse(
        json["secret_type"],
        decodePath(path, "secret_type")
      ),
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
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
