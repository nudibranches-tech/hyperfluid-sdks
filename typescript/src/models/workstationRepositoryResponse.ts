// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): WorkstationRepositoryResponse {
    return {
      ...extraProperties(json, [
        "dir",
        "id",
        "is_primary",
        "provider",
        "repo_ref",
        "url",
      ]),
      dir: json["dir"],
      id: json["id"],
      isPrimary: json["is_primary"],
      provider: json["provider"],
      repoRef: json["repo_ref"],
      url: json["url"],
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
