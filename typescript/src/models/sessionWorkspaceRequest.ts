// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type WorkspaceMode, WorkspaceModeSerializer } from "./workspaceMode.js";

export interface SessionWorkspaceRequest {
  branch?: string | null | undefined;
  createWorktree?: boolean | undefined;
  mode: WorkspaceMode;
  repo: string;
  worktree?: string | null | undefined;
}

/** Converts `SessionWorkspaceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SessionWorkspaceRequestSerializer = {
  parse(json: any, path = "$"): SessionWorkspaceRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["branch", "create_worktree", "mode", "repo", "worktree"]),
      branch:
        json["branch"] != null
          ? decodeString(json["branch"], path, "branch")
          : json["branch"],
      createWorktree:
        json["create_worktree"] != null
          ? decodeBoolean(json["create_worktree"], path, "create_worktree")
          : undefined,
      mode: WorkspaceModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      repo: decodeString(json["repo"], path, "repo"),
      worktree:
        json["worktree"] != null
          ? decodeString(json["worktree"], path, "worktree")
          : json["worktree"],
    };
  },

  serialize(value: SessionWorkspaceRequest): any {
    return {
      ...extraProperties(value, ["branch", "createWorktree", "mode", "repo", "worktree"]),
      branch: value.branch,
      create_worktree: value.createWorktree,
      mode: WorkspaceModeSerializer.serialize(value.mode),
      repo: value.repo,
      worktree: value.worktree,
    };
  },
};
