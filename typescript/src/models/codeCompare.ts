// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CodeCommit, CodeCommitSerializer } from "./codeCommit.js";
import { type CodeFileChange, CodeFileChangeSerializer } from "./codeFileChange.js";
/** What `head` brings over `base` in a product's directory: its commits and the files they change. */
export interface CodeCompare {
  /** Commits of `head` that `base` lacks. */
  ahead: number;
  /** The commit compared from; `None` for a repository's first commit, which has no parent. */
  base?: string | null | undefined;
  /** Commits of `base` that `head` lacks. */
  behind: number;
  /** The newest first. */
  commits: CodeCommit[];
  /** The files under the product's directory, in path order. */
  files: CodeFileChange[];
  head: string;
  /** The product's directory in the repository; empty at its root. */
  root: string;
}

/** Converts `CodeCompare` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeCompareSerializer = {
  parse(json: any, path = "$"): CodeCompare {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ahead",
        "base",
        "behind",
        "commits",
        "files",
        "head",
        "root",
      ]),
      ahead: decodeInteger(json["ahead"], path, "ahead"),
      base:
        json["base"] != null ? decodeString(json["base"], path, "base") : json["base"],
      behind: decodeInteger(json["behind"], path, "behind"),
      commits: decodeList(
        json["commits"],
        path,
        "commits",
        (item: any, p: string, i: number) =>
          CodeCommitSerializer.parse(item, decodePath(p, i))
      ),
      files: decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
        CodeFileChangeSerializer.parse(item, decodePath(p, i))
      ),
      head: decodeString(json["head"], path, "head"),
      root: decodeString(json["root"], path, "root"),
    };
  },

  serialize(value: CodeCompare): any {
    return {
      ...extraProperties(value, [
        "ahead",
        "base",
        "behind",
        "commits",
        "files",
        "head",
        "root",
      ]),
      ahead: value.ahead,
      base: value.base,
      behind: value.behind,
      commits: value.commits.map((item: any) => CodeCommitSerializer.serialize(item)),
      files: value.files.map((item: any) => CodeFileChangeSerializer.serialize(item)),
      head: value.head,
      root: value.root,
    };
  },
};
