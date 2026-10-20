// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface GitFileStatus {
  /** Repo-relative path. */
  path: string;
  /** Two-char porcelain status (e.g. " M", "A ", "??"). */
  status: string;
}

/** Converts `GitFileStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const GitFileStatusSerializer = {
  parse(json: any, path = "$"): GitFileStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["path", "status"]),
      path: decodeString(json["path"], path, "path"),
      status: decodeString(json["status"], path, "status"),
    };
  },

  serialize(value: GitFileStatus): any {
    return {
      ...extraProperties(value, ["path", "status"]),
      path: value.path,
      status: value.status,
    };
  },
};
