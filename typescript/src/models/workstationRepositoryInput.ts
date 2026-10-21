// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A repository to clone into a workstation. Used both at create time (for the
 * additional repositories) and by the add-a-repository endpoint.
 */
export interface WorkstationRepositoryInput {
  /**
   * SCM provider: `github`, `gitlab` or `forgejo`. Must match the
   * workstation's primary provider — the in-pod git credential helper is
   * host-blind, so a single token has to work for every repository. With
   * `gitlab` that means the same instance too, self-managed or not.
   */
  provider?: string | null | undefined;
  /** Branch/tag to check out. Defaults to `main`. */
  repoRef?: string | null | undefined;
  /** http(s) clone URL. */
  url: string;
}

/** Converts `WorkstationRepositoryInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationRepositoryInputSerializer = {
  parse(json: any, path = "$"): WorkstationRepositoryInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["provider", "repo_ref", "url"]),
      provider:
        json["provider"] != null
          ? decodeString(json["provider"], path, "provider")
          : json["provider"],
      repoRef:
        json["repo_ref"] != null
          ? decodeString(json["repo_ref"], path, "repo_ref")
          : json["repo_ref"],
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: WorkstationRepositoryInput): any {
    return {
      ...extraProperties(value, ["provider", "repoRef", "url"]),
      provider: value.provider,
      repo_ref: value.repoRef,
      url: value.url,
    };
  },
};
