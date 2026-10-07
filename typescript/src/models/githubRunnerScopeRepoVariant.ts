// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Register on a single repository. Requires the far broader
 * `Administration: read & write` App permission.
 */
export interface GithubRunnerScopeRepoVariant {
  kind: "repo";
  /** Repository name. */
  name: string;
  /** Repository owner (user or organization login). */
  owner: string;
}

/** Converts `GithubRunnerScopeRepoVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubRunnerScopeRepoVariantSerializer = {
  parse(json: any): GithubRunnerScopeRepoVariant {
    return {
      ...extraProperties(json, ["kind", "name", "owner"]),
      kind: json["kind"] ?? "repo",
      name: json["name"],
      owner: json["owner"],
    };
  },

  serialize(value: GithubRunnerScopeRepoVariant): any {
    return {
      ...extraProperties(value, ["kind", "name", "owner"]),
      kind: value.kind ?? "repo",
      name: value.name,
      owner: value.owner,
    };
  },
};
