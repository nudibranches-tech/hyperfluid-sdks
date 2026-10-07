// this file is @generated
import { extraProperties } from "../json.js";
import { type AgentWorktree, AgentWorktreeSerializer } from "./agentWorktree.js";

export interface AgentWorkspaces {
  branches: string[];
  currentBranch: string;
  worktrees: AgentWorktree[];
}

/** Converts `AgentWorkspaces` values from (`parse`) and to (`serialize`) their JSON form. */
export const AgentWorkspacesSerializer = {
  parse(json: any): AgentWorkspaces {
    return {
      ...extraProperties(json, ["branches", "current_branch", "worktrees"]),
      branches: json["branches"],
      currentBranch: json["current_branch"],
      worktrees: json["worktrees"].map((item: any) =>
        AgentWorktreeSerializer.parse(item)
      ),
    };
  },

  serialize(value: AgentWorkspaces): any {
    return {
      ...extraProperties(value, ["branches", "currentBranch", "worktrees"]),
      branches: value.branches,
      current_branch: value.currentBranch,
      worktrees: value.worktrees.map((item: any) =>
        AgentWorktreeSerializer.serialize(item)
      ),
    };
  },
};
