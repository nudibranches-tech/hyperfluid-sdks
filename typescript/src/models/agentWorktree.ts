// this file is @generated
import { extraProperties } from "../json.js";

export interface AgentWorktree {
  branch: string;
  isMain: boolean;
  path: string;
}

/** Converts `AgentWorktree` values from (`parse`) and to (`serialize`) their JSON form. */
export const AgentWorktreeSerializer = {
  parse(json: any): AgentWorktree {
    return {
      ...extraProperties(json, ["branch", "is_main", "path"]),
      branch: json["branch"],
      isMain: json["is_main"],
      path: json["path"],
    };
  },

  serialize(value: AgentWorktree): any {
    return {
      ...extraProperties(value, ["branch", "isMain", "path"]),
      branch: value.branch,
      is_main: value.isMain,
      path: value.path,
    };
  },
};
