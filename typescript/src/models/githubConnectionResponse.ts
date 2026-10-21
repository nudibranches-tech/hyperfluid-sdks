// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** Metadata for a stored `GithubConnection` (never includes the credential). */
export interface GithubConnectionResponse {
  /** GitHub base URL (`https://github.com` unless GHES). */
  baseUrl: string;
  createdAt: Date;
  /** `"pat"` or `"github_app"`. */
  kind: string;
  /** Connection name (leaf, as used in `CreateGithubRunnerRequest.connection`). */
  name: string;
}

/** Converts `GithubConnectionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubConnectionResponseSerializer = {
  parse(json: any, path = "$"): GithubConnectionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["base_url", "created_at", "kind", "name"]),
      baseUrl: decodeString(json["base_url"], path, "base_url"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: GithubConnectionResponse): any {
    return {
      ...extraProperties(value, ["baseUrl", "createdAt", "kind", "name"]),
      base_url: value.baseUrl,
      created_at: value.createdAt,
      kind: value.kind,
      name: value.name,
    };
  },
};
