// this file is @generated
import { decodeString } from "../decode.js";
/** What a commit did to a file. */
export const CodeFileStatus = {
  Added: "added",
  Modified: "modified",
  Removed: "removed",
  Renamed: "renamed",
} as const;
export type CodeFileStatus = (typeof CodeFileStatus)[keyof typeof CodeFileStatus];

/** Converts `CodeFileStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeFileStatusSerializer = {
  parse(json: any, path = "$"): CodeFileStatus {
    return decodeString(json, path) as CodeFileStatus;
  },

  serialize(value: CodeFileStatus | (string & {})): any {
    return value;
  },
};
