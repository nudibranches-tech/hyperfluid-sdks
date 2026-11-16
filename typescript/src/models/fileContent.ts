// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface FileContent {
  /** UTF-8 content. Empty for binary, too-large, missing, or non-regular files. */
  content: string;
  /**
   * True when the file may be edited in-browser (regular + UTF-8 + within the
   * editable size cap).
   */
  editable: boolean;
  /**
   * sha256 of the on-disk bytes — the autosave precondition token. Empty when
   * the file does not exist.
   */
  hash: string;
  path: string;
  /**
   * Why the file is view-only / unavailable when `editable` is false:
   * `missing` | `directory` | `binary` | `too_large` | `outside_repository`
   * (the path resolves outside the clone through a symlink). `None` when
   * editable.
   */
  reason?: string | null | undefined;
  /** File size in bytes (0 when missing). */
  size: number;
}

/** Converts `FileContent` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileContentSerializer = {
  parse(json: any, path = "$"): FileContent {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "editable", "hash", "path", "reason", "size"]),
      content: decodeString(json["content"], path, "content"),
      editable: decodeBoolean(json["editable"], path, "editable"),
      hash: decodeString(json["hash"], path, "hash"),
      path: decodeString(json["path"], path, "path"),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      size: decodeInteger(json["size"], path, "size"),
    };
  },

  serialize(value: FileContent): any {
    return {
      ...extraProperties(value, [
        "content",
        "editable",
        "hash",
        "path",
        "reason",
        "size",
      ]),
      content: value.content,
      editable: value.editable,
      hash: value.hash,
      path: value.path,
      reason: value.reason,
      size: value.size,
    };
  },
};
