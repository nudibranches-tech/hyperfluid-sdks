// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type GithubConnectionCredentialDto,
  GithubConnectionCredentialDtoSerializer,
} from "./githubConnectionCredentialDto.js";
/** Request body for updating a `GithubConnection`. */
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
