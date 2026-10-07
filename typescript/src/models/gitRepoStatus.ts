// this file is @generated
import { extraProperties } from "../json.js";
/**
 * A workstation repository with the live state of its clone. This is what the
 * Source Control panel's repo switcher renders: one entry per repo, each with
 * enough state to show a badge without a round-trip per repo.
 */
export interface GitRepoStatus {
  /** Current branch. Empty when not cloned. */
  branch: string;
  /**
   * False when the directory is not (yet) a git clone in the pod: the
   * workstation was just created, the clone failed, or the repo was added
   * while the pod was down.
   */
  cloned: boolean;
  /** Clone directory under `/workspace` — the value to pass back as `repo`. */
  dir: string;
  /** Whether the working tree has uncommitted changes. */
  dirty: boolean;
  /** `null` for the primary repository, which cannot be removed. */
  id?: string | null | undefined;
  isPrimary: boolean;
  url: string;
}

/** Converts `GitRepoStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const GitRepoStatusSerializer = {
  parse(json: any): GitRepoStatus {
    return {
      ...extraProperties(json, [
        "branch",
        "cloned",
        "dir",
        "dirty",
        "id",
        "is_primary",
        "url",
      ]),
      branch: json["branch"],
      cloned: json["cloned"],
      dir: json["dir"],
      dirty: json["dirty"],
      id: json["id"],
      isPrimary: json["is_primary"],
      url: json["url"],
    };
  },

  serialize(value: GitRepoStatus): any {
    return {
      ...extraProperties(value, [
        "branch",
        "cloned",
        "dir",
        "dirty",
        "id",
        "isPrimary",
        "url",
      ]),
      branch: value.branch,
      cloned: value.cloned,
      dir: value.dir,
      dirty: value.dirty,
      id: value.id,
      is_primary: value.isPrimary,
      url: value.url,
    };
  },
};
