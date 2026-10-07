// this file is @generated
import { extraProperties } from "../json.js";
import { type GitFileStatus, GitFileStatusSerializer } from "./gitFileStatus.js";

export interface GitDiff {
  /** True when the working tree has no changes. */
  clean: boolean;
  /** Full `git diff` (unstaged working-tree changes), capped. */
  diff: string;
  files: GitFileStatus[];
}

/** Converts `GitDiff` values from (`parse`) and to (`serialize`) their JSON form. */
export const GitDiffSerializer = {
  parse(json: any): GitDiff {
    return {
      ...extraProperties(json, ["clean", "diff", "files"]),
      clean: json["clean"],
      diff: json["diff"],
      files: json["files"].map((item: any) => GitFileStatusSerializer.parse(item)),
    };
  },

  serialize(value: GitDiff): any {
    return {
      ...extraProperties(value, ["clean", "diff", "files"]),
      clean: value.clean,
      diff: value.diff,
      files: value.files.map((item: any) => GitFileStatusSerializer.serialize(item)),
    };
  },
};
