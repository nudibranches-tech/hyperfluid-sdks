// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * One repo file surfaced by the read-only file finder. `path` is repo-relative
 * (the shape opencode's `/find/file` returns); `name` is the basename, derived
 * here so the frontend doesn't have to split paths.
 */
export interface WorkstationFile {
  /**
   * True for an EMPTY folder. The tree infers every other folder from the
   * file paths nested under it, so only a folder with nothing inside (just
   * created from the tree, say) needs its own entry. Always false in search
   * results.
   */
  isDir?: boolean | undefined;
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
      ...extraProperties(json, ["is_dir", "name", "path"]),
      isDir:
        json["is_dir"] != null
          ? decodeBoolean(json["is_dir"], path, "is_dir")
          : undefined,
      name: decodeString(json["name"], path, "name"),
      path: decodeString(json["path"], path, "path"),
    };
  },

  serialize(value: WorkstationFile): any {
    return {
      ...extraProperties(value, ["isDir", "name", "path"]),
      is_dir: value.isDir,
      name: value.name,
      path: value.path,
    };
  },
};
