// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type GithubRunnerScopeOrgVariant,
  GithubRunnerScopeOrgVariantSerializer,
} from "./githubRunnerScopeOrgVariant.js";
import {
  type GithubRunnerScopeRepoVariant,
  GithubRunnerScopeRepoVariantSerializer,
} from "./githubRunnerScopeRepoVariant.js";

export interface GithubRunnerScopeOrg extends GithubRunnerScopeOrgVariant {
  kind: "org";
}
export interface GithubRunnerScopeRepo extends GithubRunnerScopeRepoVariant {
  kind: "repo";
}

/** Where the runner scale set registers on GitHub. */
export type GithubRunnerScope = GithubRunnerScopeOrg | GithubRunnerScopeRepo;

/** Converts `GithubRunnerScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubRunnerScopeSerializer = {
  parse(json: any, path = "$"): GithubRunnerScope {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "org":
        return {
          ...GithubRunnerScopeOrgVariantSerializer.parse(json, path),
          kind: "org",
        };
      case "repo":
        return {
          ...GithubRunnerScopeRepoVariantSerializer.parse(json, path),
          kind: "repo",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: GithubRunnerScope): any {
    switch (value.kind) {
      case "org":
        return {
          ...GithubRunnerScopeOrgVariantSerializer.serialize(value),
          kind: "org",
        };
      case "repo":
        return {
          ...GithubRunnerScopeRepoVariantSerializer.serialize(value),
          kind: "repo",
        };
      default:
        return value;
    }
  },
};
