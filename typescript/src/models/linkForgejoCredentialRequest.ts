// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface LinkForgejoCredentialRequest {
  /**
   * Name of the Git Credential secret to keep the token in. Absent:
   * `<environment>/git/forgejo-<your Forgejo login>`. An existing Git
   * Credential of that name gets the new token.
   */
  name?: string | null | undefined;
}

/** Converts `LinkForgejoCredentialRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const LinkForgejoCredentialRequestSerializer = {
  parse(json: any, path = "$"): LinkForgejoCredentialRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name"]),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
    };
  },

  serialize(value: LinkForgejoCredentialRequest): any {
    return {
      ...extraProperties(value, ["name"]),
      name: value.name,
    };
  },
};
