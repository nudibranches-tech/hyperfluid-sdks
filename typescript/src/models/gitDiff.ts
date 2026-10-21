// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): GitDiff {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["clean", "diff", "files"]),
      clean: decodeBoolean(json["clean"], path, "clean"),
      diff: decodeString(json["diff"], path, "diff"),
      files: decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
        GitFileStatusSerializer.parse(item, decodePath(p, i))
      ),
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
