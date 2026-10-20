// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One repo file surfaced by the read-only file finder. `path` is repo-relative
 * (the shape opencode's `/find/file` returns); `name` is the basename, derived
 * here so the frontend doesn't have to split paths.
 */
export interface WorkstationFile {
  /** Basename, e.g. `main.rs`. */
  name: string;
  /** Repo-relative path, e.g. `src/main.rs`. */
  path: string;
}

/** Converts `WorkstationFile` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationFileSerializer = {
  parse(json: any, path = "$"): WorkstationFile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "path"]),
      name: decodeString(json["name"], path, "name"),
      path: decodeString(json["path"], path, "path"),
    };
  },

  serialize(value: WorkstationFile): any {
    return {
      ...extraProperties(value, ["name", "path"]),
      name: value.name,
      path: value.path,
    };
  },
};
