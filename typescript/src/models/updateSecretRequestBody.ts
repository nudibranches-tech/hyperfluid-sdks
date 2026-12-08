// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface UpdateSecretRequestBody {
  /** `null` clears the description; absent keeps the current value. */
  description?: string | null | undefined;
  /**
   * Rotate the token of an `scm_credential` secret and keep everything else
   * it holds (provider, username, instance URL, environment). Write-only:
   * the browser never reads the stored credential back, so a rotation does
   * not need to rebuild the object it replaces. Mutually exclusive with
   * `value`, accepted alone, and only for `scm_credential` secrets. 1 to
   * 4096 bytes with no whitespace or control characters.
   */
  scmToken?: string | null | undefined;
  tags?: string[] | null | undefined;
  /**
   * A new value, in the shape the secret's type calls for (see the create
   * request); a value of another shape is refused with a `400`.
   */
  value?: unknown | undefined;
}

/** Converts `UpdateSecretRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateSecretRequestBodySerializer = {
  parse(json: any, path = "$"): UpdateSecretRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "scm_token", "tags", "value"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      scmToken:
        json["scm_token"] != null
          ? decodeString(json["scm_token"], path, "scm_token")
          : json["scm_token"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
      value: json["value"],
    };
  },

  serialize(value: UpdateSecretRequestBody): any {
    return {
      ...extraProperties(value, ["description", "scmToken", "tags", "value"]),
      description: value.description,
      scm_token: value.scmToken,
      tags: value.tags,
      value: value.value,
    };
  },
};
