// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type DiffLine, DiffLineSerializer } from "./diffLine.js";
/** A run of changed lines with their context. */
export interface DiffHunk {
  lines: DiffLine[];
  newLines: number;
  newStart: number;
  oldLines: number;
  /** The first line of the hunk on each side, from 1 (0 when that side is empty). */
  oldStart: number;
}

/** Converts `DiffHunk` values from (`parse`) and to (`serialize`) their JSON form. */
export const DiffHunkSerializer = {
  parse(json: any, path = "$"): DiffHunk {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "lines",
        "new_lines",
        "new_start",
        "old_lines",
        "old_start",
      ]),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        DiffLineSerializer.parse(item, decodePath(p, i))
      ),
      newLines: decodeInteger(json["new_lines"], path, "new_lines"),
      newStart: decodeInteger(json["new_start"], path, "new_start"),
      oldLines: decodeInteger(json["old_lines"], path, "old_lines"),
      oldStart: decodeInteger(json["old_start"], path, "old_start"),
    };
  },

  serialize(value: DiffHunk): any {
    return {
      ...extraProperties(value, [
        "lines",
        "newLines",
        "newStart",
        "oldLines",
        "oldStart",
      ]),
      lines: value.lines.map((item: any) => DiffLineSerializer.serialize(item)),
      new_lines: value.newLines,
      new_start: value.newStart,
      old_lines: value.oldLines,
      old_start: value.oldStart,
    };
  },
};
