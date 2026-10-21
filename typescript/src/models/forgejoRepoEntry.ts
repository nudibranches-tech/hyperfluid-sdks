// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A repository in the org's in-cluster Forgejo. */
export interface ForgejoRepoEntry {
  /**
   * In-cluster git clone URL. Feed this directly to the workstation's
   * `repository.url` — it routes to the forge over the cluster network with
   * no external egress.
   *
   * Shape: `http://ca-{forge_container_app}.{forge_namespace}.svc.cluster.local:3000/{full_name}.git`
   */
  cloneUrl: string;
  /** Default branch — pre-fills the branch picker as a sensible starting point. */
  defaultBranch: string;
  /** Canonical `owner/name` identifier (e.g. `default/my-service`). */
  fullName: string;
}

/** Converts `ForgejoRepoEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForgejoRepoEntrySerializer = {
  parse(json: any, path = "$"): ForgejoRepoEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["clone_url", "default_branch", "full_name"]),
      cloneUrl: decodeString(json["clone_url"], path, "clone_url"),
      defaultBranch: decodeString(json["default_branch"], path, "default_branch"),
      fullName: decodeString(json["full_name"], path, "full_name"),
    };
  },

  serialize(value: ForgejoRepoEntry): any {
    return {
      ...extraProperties(value, ["cloneUrl", "defaultBranch", "fullName"]),
      clone_url: value.cloneUrl,
      default_branch: value.defaultBranch,
      full_name: value.fullName,
    };
  },
};
