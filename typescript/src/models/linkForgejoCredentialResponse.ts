// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface LinkForgejoCredentialResponse {
  /** Name of the Git Credential secret that holds the token. */
  credential: string;
  /** An existing secret of that name was given the new token. */
  replaced: boolean;
  /** Forgejo login the token acts as: the caller's own. */
  username: string;
}

/** Converts `LinkForgejoCredentialResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const LinkForgejoCredentialResponseSerializer = {
  parse(json: any, path = "$"): LinkForgejoCredentialResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["credential", "replaced", "username"]),
      credential: decodeString(json["credential"], path, "credential"),
      replaced: decodeBoolean(json["replaced"], path, "replaced"),
      username: decodeString(json["username"], path, "username"),
    };
  },

  serialize(value: LinkForgejoCredentialResponse): any {
    return {
      ...extraProperties(value, ["credential", "replaced", "username"]),
      credential: value.credential,
      replaced: value.replaced,
      username: value.username,
    };
  },
};
