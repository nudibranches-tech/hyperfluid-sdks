// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateFolderRequest {
  /**
   * Repo-relative path of the folder to create; missing parents are created
   * too.
   */
  path: string;
  /**
   * Clone directory of the repository `path` is relative to. Absent = the
   * primary repository.
   */
  repo?: string | null | undefined;
}

/** Converts `CreateFolderRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFolderRequestSerializer = {
  parse(json: any, path = "$"): CreateFolderRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["path", "repo"]),
      path: decodeString(json["path"], path, "path"),
      repo:
        json["repo"] != null ? decodeString(json["repo"], path, "repo") : json["repo"],
    };
  },

  serialize(value: CreateFolderRequest): any {
    return {
      ...extraProperties(value, ["path", "repo"]),
      path: value.path,
      repo: value.repo,
    };
  },
};
