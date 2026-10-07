// this file is @generated

export const WorkspaceMode = {
  Repository: "repository",
  NewWorktree: "new_worktree",
  ExistingWorktree: "existing_worktree",
  Branch: "branch",
} as const;
export type WorkspaceMode =
  | (typeof WorkspaceMode)[keyof typeof WorkspaceMode]
  | (string & {});

/** Converts `WorkspaceMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkspaceModeSerializer = {
  parse(json: any): WorkspaceMode {
    return json;
  },

  serialize(value: WorkspaceMode): any {
    return value;
  },
};
