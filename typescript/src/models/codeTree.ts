// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CodeTreeFile, CodeTreeFileSerializer } from "./codeTreeFile.js";
/** The files of a product's directory at a commit. */
export interface CodeTree {
  /** In path order. */
  files: CodeTreeFile[];
  /** What was asked: a branch or a commit. */
  rev: string;
  root: string;
  /** The commit it named. */
  sha: string;
}

/** Converts `CodeTree` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeTreeSerializer = {
  parse(json: any, path = "$"): CodeTree {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["files", "rev", "root", "sha"]),
      files: decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
        CodeTreeFileSerializer.parse(item, decodePath(p, i))
      ),
      rev: decodeString(json["rev"], path, "rev"),
      root: decodeString(json["root"], path, "root"),
      sha: decodeString(json["sha"], path, "sha"),
    };
  },

  serialize(value: CodeTree): any {
    return {
      ...extraProperties(value, ["files", "rev", "root", "sha"]),
      files: value.files.map((item: any) => CodeTreeFileSerializer.serialize(item)),
      rev: value.rev,
      root: value.root,
      sha: value.sha,
    };
  },
};
