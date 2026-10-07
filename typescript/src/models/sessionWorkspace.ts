// this file is @generated
import { extraProperties } from "../json.js";

export interface SessionWorkspace {
  branch: string;
  directory: string;
  repo: string;
  worktree: boolean;
}

/** Converts `SessionWorkspace` values from (`parse`) and to (`serialize`) their JSON form. */
export const SessionWorkspaceSerializer = {
  parse(json: any): SessionWorkspace {
    return {
      ...extraProperties(json, ["branch", "directory", "repo", "worktree"]),
      branch: json["branch"],
      directory: json["directory"],
      repo: json["repo"],
      worktree: json["worktree"],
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
