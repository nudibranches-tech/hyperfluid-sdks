// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type GithubConnectionCredentialDto,
  GithubConnectionCredentialDtoSerializer,
} from "./githubConnectionCredentialDto.js";
/**
 * Request body for updating a `GithubConnection`.
 *
 * Not `Serialize`, for the same reason as [`CreateGithubConnectionRequest`].
 *
 * The credential is mandatory even when only the host is moving. A stored
 * credential is write-only — no endpoint hands one back — so there is nothing
 * to partially edit, and re-proving the replacement against the effective host
 * is what keeps "I updated the connection" from meaning "my pools start
 * failing at the next token refresh".
 *
 * The name is not editable: it is what every pool's `connection_secret_name`
 * resolves through, so a rename is a delete plus a create, not an update.
 */
export interface UpdateGithubConnectionRequest {
  /**
   * GitHub base URL. Absent keeps the stored host; changing it is refused
   * while any runner pool still registers against the old one.
   */
  baseUrl?: string | null | undefined;
  credential: GithubConnectionCredentialDto;
}

/** Converts `UpdateGithubConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateGithubConnectionRequestSerializer = {
  parse(json: any, path = "$"): UpdateGithubConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["base_url", "credential"]),
      baseUrl:
        json["base_url"] != null
          ? decodeString(json["base_url"], path, "base_url")
          : json["base_url"],
      credential: GithubConnectionCredentialDtoSerializer.parse(
        json["credential"],
        decodePath(path, "credential")
      ),
    };
  },

  serialize(value: UpdateGithubConnectionRequest): any {
    return {
      ...extraProperties(value, ["baseUrl", "credential"]),
      base_url: value.baseUrl,
      credential: GithubConnectionCredentialDtoSerializer.serialize(value.credential),
    };
  },
};
