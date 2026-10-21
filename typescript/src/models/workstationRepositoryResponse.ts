// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** One repository of a workstation, as the console shows it. */
export interface WorkstationRepositoryResponse {
  /**
   * Directory the repo is cloned into, relative to `/workspace`. This is the
   * value to pass as the `repo` parameter on the git and file endpoints.
   */
  dir: string;
  /**
   * `null` for the primary repository: it has no row of its own and cannot be
   * removed (it is the workstation's identity, fixed at create time).
   */
  id?: string | null | undefined;
  isPrimary: boolean;
  provider: string;
  repoRef: string;
  url: string;
}

/** Converts `WorkstationRepositoryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationRepositoryResponseSerializer = {
  parse(json: any, path = "$"): WorkstationRepositoryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "dir",
        "id",
        "is_primary",
        "provider",
        "repo_ref",
        "url",
      ]),
      dir: decodeString(json["dir"], path, "dir"),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      isPrimary: decodeBoolean(json["is_primary"], path, "is_primary"),
      provider: decodeString(json["provider"], path, "provider"),
      repoRef: decodeString(json["repo_ref"], path, "repo_ref"),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: WorkstationRepositoryResponse): any {
    return {
      ...extraProperties(value, ["dir", "id", "isPrimary", "provider", "repoRef", "url"]),
      dir: value.dir,
      id: value.id,
      is_primary: value.isPrimary,
      provider: value.provider,
      repo_ref: value.repoRef,
      url: value.url,
    };
  },
};
