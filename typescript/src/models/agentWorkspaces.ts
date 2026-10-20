// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type AgentWorktree, AgentWorktreeSerializer } from "./agentWorktree.js";

export interface AgentWorkspaces {
  branches: string[];
  currentBranch: string;
  worktrees: AgentWorktree[];
}

/** Converts `AgentWorkspaces` values from (`parse`) and to (`serialize`) their JSON form. */
export const AgentWorkspacesSerializer = {
  parse(json: any, path = "$"): AgentWorkspaces {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["branches", "current_branch", "worktrees"]),
      branches: decodeList(
        json["branches"],
        path,
        "branches",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      currentBranch: decodeString(json["current_branch"], path, "current_branch"),
      worktrees: decodeList(
        json["worktrees"],
        path,
        "worktrees",
        (item: any, p: string, i: number) =>
          AgentWorktreeSerializer.parse(item, decodePath(p, i))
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
