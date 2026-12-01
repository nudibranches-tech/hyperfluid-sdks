// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface CodeChangedFile {
  additions: number;
  deletions: number;
  path: string;
  /** `added`, `deleted` or `modified`. */
  status: string;
}

/** Converts `CodeChangedFile` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeChangedFileSerializer = {
  parse(json: any, path = "$"): CodeChangedFile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["additions", "deletions", "path", "status"]),
      additions: decodeInteger(json["additions"], path, "additions"),
      deletions: decodeInteger(json["deletions"], path, "deletions"),
      path: decodeString(json["path"], path, "path"),
      status: decodeString(json["status"], path, "status"),
    };
  },

  serialize(value: CodeChangedFile): any {
    return {
      ...extraProperties(value, ["additions", "deletions", "path", "status"]),
      additions: value.additions,
      deletions: value.deletions,
      path: value.path,
      status: value.status,
    };
  },
};
