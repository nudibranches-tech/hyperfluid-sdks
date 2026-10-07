// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  parse(json: any): GithubConnectionResponse {
    return {
      ...extraProperties(json, ["base_url", "created_at", "kind", "name"]),
      baseUrl: json["base_url"],
      createdAt: parseDateTime(json["created_at"]),
      kind: json["kind"],
      name: json["name"],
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
