// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface SessionWorkspace {
  branch: string;
  directory: string;
  repo: string;
  worktree: boolean;
}

/** Converts `SessionWorkspace` values from (`parse`) and to (`serialize`) their JSON form. */
export const SessionWorkspaceSerializer = {
  parse(json: any, path = "$"): SessionWorkspace {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["branch", "directory", "repo", "worktree"]),
      branch: decodeString(json["branch"], path, "branch"),
      directory: decodeString(json["directory"], path, "directory"),
      repo: decodeString(json["repo"], path, "repo"),
      worktree: decodeBoolean(json["worktree"], path, "worktree"),
    };
  },

  serialize(value: SessionWorkspace): any {
    return {
      ...extraProperties(value, ["branch", "directory", "repo", "worktree"]),
      branch: value.branch,
      directory: value.directory,
      repo: value.repo,
      worktree: value.worktree,
    };
  },
};
