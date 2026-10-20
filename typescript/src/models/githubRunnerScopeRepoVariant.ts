// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): GithubRunnerScopeRepoVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name", "owner"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "repo")
          : "repo",
      name: decodeString(json["name"], path, "name"),
      owner: decodeString(json["owner"], path, "owner"),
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
