// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CodeChangedFile, CodeChangedFileSerializer } from "./codeChangedFile.js";
/**
 * The working branch against the base it started from, uncommitted work
 * included.
 */
export interface CodeChanges {
  /** Unified diff of every file, capped by opencode. */
  diff: string;
  files: CodeChangedFile[];
}

/** Converts `CodeChanges` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeChangesSerializer = {
  parse(json: any, path = "$"): CodeChanges {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["diff", "files"]),
      diff: decodeString(json["diff"], path, "diff"),
      files: decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
        CodeChangedFileSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: CodeChanges): any {
    return {
      ...extraProperties(value, ["diff", "files"]),
      diff: value.diff,
      files: value.files.map((item: any) => CodeChangedFileSerializer.serialize(item)),
    };
  },
};
