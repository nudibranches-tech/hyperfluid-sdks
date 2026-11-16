// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** Rename or move a file or folder, inside one clone or between two. */
export interface MoveWorkstationPathRequest {
  /** Repo-relative path of the entry to move. */
  from: string;
  /**
   * Replace `to` when it is a file and `from` is a file too. Otherwise
   * anything already at `to` is a 409.
   */
  overwrite?: boolean | undefined;
  /** Clone directory `from` is relative to. Absent = the primary repository. */
  repo?: string | null | undefined;
  /** Repo-relative path it should have afterwards (its new name included). */
  to: string;
  /** Clone directory `to` is relative to. Absent = the same clone as `from`. */
  toRepo?: string | null | undefined;
}

/** Converts `MoveWorkstationPathRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const MoveWorkstationPathRequestSerializer = {
  parse(json: any, path = "$"): MoveWorkstationPathRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "overwrite", "repo", "to", "to_repo"]),
      from: decodeString(json["from"], path, "from"),
      overwrite:
        json["overwrite"] != null
          ? decodeBoolean(json["overwrite"], path, "overwrite")
          : undefined,
      repo:
        json["repo"] != null ? decodeString(json["repo"], path, "repo") : json["repo"],
      to: decodeString(json["to"], path, "to"),
      toRepo:
        json["to_repo"] != null
          ? decodeString(json["to_repo"], path, "to_repo")
          : json["to_repo"],
    };
  },

  serialize(value: MoveWorkstationPathRequest): any {
    return {
      ...extraProperties(value, ["from", "overwrite", "repo", "to", "toRepo"]),
      from: value.from,
      overwrite: value.overwrite,
      repo: value.repo,
      to: value.to,
      to_repo: value.toRepo,
    };
  },
};
