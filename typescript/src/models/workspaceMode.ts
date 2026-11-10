// this file is @generated
import { decodeString } from "../decode.js";

export const WorkspaceMode = {
  Repository: "repository",
  NewWorktree: "new_worktree",
  ExistingWorktree: "existing_worktree",
  Branch: "branch",
} as const;
export type WorkspaceMode = (typeof WorkspaceMode)[keyof typeof WorkspaceMode];

/** Converts `WorkspaceMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkspaceModeSerializer = {
  parse(json: any, path = "$"): WorkspaceMode {
    return decodeString(json, path) as WorkspaceMode;
  },

  serialize(value: WorkspaceMode | (string & {})): any {
    return value;
  },
};
