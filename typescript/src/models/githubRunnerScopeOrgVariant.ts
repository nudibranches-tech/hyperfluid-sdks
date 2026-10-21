// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Register at the GitHub organization level — the preferred scope (the
 * GitHub App needs only `Self-hosted runners: read & write`).
 */
export interface GithubRunnerScopeOrgVariant {
  kind: "org";
  /** GitHub organization login (e.g. `nudibranches-tech`). */
  login: string;
}

/** Converts `GithubRunnerScopeOrgVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubRunnerScopeOrgVariantSerializer = {
  parse(json: any, path = "$"): GithubRunnerScopeOrgVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "login"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "org")
          : "org",
      login: decodeString(json["login"], path, "login"),
    };
  },

  serialize(value: GithubRunnerScopeOrgVariant): any {
    return {
      ...extraProperties(value, ["kind", "login"]),
      kind: value.kind ?? "org",
      login: value.login,
    };
  },
};
