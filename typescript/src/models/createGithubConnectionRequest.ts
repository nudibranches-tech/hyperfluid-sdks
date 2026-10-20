// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type GithubConnectionCredentialDto,
  GithubConnectionCredentialDtoSerializer,
} from "./githubConnectionCredentialDto.js";
/**
 * Request body for creating a `GithubConnection`.
 *
 * Not `Serialize` for the same reason as [`GithubConnectionCredentialDto`]:
 * it carries one.
 */
export interface CreateGithubConnectionRequest {
  /** GitHub base URL. Defaults to `https://github.com`; set for GHES. */
  baseUrl?: string | null | undefined;
  credential: GithubConnectionCredentialDto;
  /**
   * Connection name — a DNS-1123-style label (lowercase alphanumerics and
   * hyphens), unique per organization.
   */
  name: string;
}

/** Converts `CreateGithubConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateGithubConnectionRequestSerializer = {
  parse(json: any, path = "$"): CreateGithubConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["base_url", "credential", "name"]),
      baseUrl:
        json["base_url"] != null
          ? decodeString(json["base_url"], path, "base_url")
          : json["base_url"],
      credential: GithubConnectionCredentialDtoSerializer.parse(
        json["credential"],
        decodePath(path, "credential")
      ),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: CreateGithubConnectionRequest): any {
    return {
      ...extraProperties(value, ["baseUrl", "credential", "name"]),
      base_url: value.baseUrl,
      credential: GithubConnectionCredentialDtoSerializer.serialize(value.credential),
      name: value.name,
    };
  },
};
