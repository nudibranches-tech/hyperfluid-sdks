// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface AgentWorktree {
  branch: string;
  isMain: boolean;
  path: string;
}

/** Converts `AgentWorktree` values from (`parse`) and to (`serialize`) their JSON form. */
export const AgentWorktreeSerializer = {
  parse(json: any, path = "$"): AgentWorktree {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["branch", "is_main", "path"]),
      branch: decodeString(json["branch"], path, "branch"),
      isMain: decodeBoolean(json["is_main"], path, "is_main"),
      path: decodeString(json["path"], path, "path"),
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
