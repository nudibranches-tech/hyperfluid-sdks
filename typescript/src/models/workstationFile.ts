// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): WorkstationFile {
    return {
      ...extraProperties(json, ["name", "path"]),
      name: json["name"],
      path: json["path"],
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
