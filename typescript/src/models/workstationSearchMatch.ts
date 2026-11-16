// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One line that matched. */
export interface WorkstationSearchMatch {
  /**
   * 1-based BYTE offset of the first match in the line (git's `--column`);
   * the client converts it for display.
   */
  column: number;
  /** 1-based line number. */
  line: number;
  /** Repo-relative path of the file. */
  path: string;
  /** The line, cut to 300 characters, without its line break. */
  preview: string;
  /** The line was longer than the preview. */
  previewTruncated: boolean;
}

/** Converts `WorkstationSearchMatch` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationSearchMatchSerializer = {
  parse(json: any, path = "$"): WorkstationSearchMatch {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "column",
        "line",
        "path",
        "preview",
        "preview_truncated",
      ]),
      column: decodeInteger(json["column"], path, "column"),
      line: decodeInteger(json["line"], path, "line"),
      path: decodeString(json["path"], path, "path"),
      preview: decodeString(json["preview"], path, "preview"),
      previewTruncated: decodeBoolean(
        json["preview_truncated"],
        path,
        "preview_truncated"
      ),
    };
  },

  serialize(value: WorkstationSearchMatch): any {
    return {
      ...extraProperties(value, [
        "column",
        "line",
        "path",
        "preview",
        "previewTruncated",
      ]),
      column: value.column,
      line: value.line,
      path: value.path,
      preview: value.preview,
      preview_truncated: value.previewTruncated,
    };
  },
};
