// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CodeFileStatus, CodeFileStatusSerializer } from "./codeFileStatus.js";
import { type CodeUnreadable, CodeUnreadableSerializer } from "./codeUnreadable.js";
import { type DiffHunk, DiffHunkSerializer } from "./diffHunk.js";
/** One file of a comparison, line by line. */
export interface FileDiff {
  additions: number;
  base?: string | null | undefined;
  deletions: number;
  head: string;
  hunks: DiffHunk[];
  path: string;
  status: CodeFileStatus | (string & {});
  unreadable?: (CodeUnreadable | (string & {})) | null | undefined;
}

/** Converts `FileDiff` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileDiffSerializer = {
  parse(json: any, path = "$"): FileDiff {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "additions",
        "base",
        "deletions",
        "head",
        "hunks",
        "path",
        "status",
        "unreadable",
      ]),
      additions: decodeInteger(json["additions"], path, "additions"),
      base:
        json["base"] != null ? decodeString(json["base"], path, "base") : json["base"],
      deletions: decodeInteger(json["deletions"], path, "deletions"),
      head: decodeString(json["head"], path, "head"),
      hunks: decodeList(json["hunks"], path, "hunks", (item: any, p: string, i: number) =>
        DiffHunkSerializer.parse(item, decodePath(p, i))
      ),
      path: decodeString(json["path"], path, "path"),
      status: CodeFileStatusSerializer.parse(json["status"], decodePath(path, "status")),
      unreadable:
        json["unreadable"] != null
          ? CodeUnreadableSerializer.parse(
              json["unreadable"],
              decodePath(path, "unreadable")
            )
          : json["unreadable"],
    };
  },

  serialize(value: FileDiff): any {
    return {
      ...extraProperties(value, [
        "additions",
        "base",
        "deletions",
        "head",
        "hunks",
        "path",
        "status",
        "unreadable",
      ]),
      additions: value.additions,
      base: value.base,
      deletions: value.deletions,
      head: value.head,
      hunks: value.hunks.map((item: any) => DiffHunkSerializer.serialize(item)),
      path: value.path,
      status: CodeFileStatusSerializer.serialize(value.status),
      unreadable:
        value.unreadable != null
          ? CodeUnreadableSerializer.serialize(value.unreadable)
          : value.unreadable,
    };
  },
};
