// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ScmRepoAccess, ScmRepoAccessSerializer } from "./scmRepoAccess.js";

export interface ScmRepositoryAccess {
  access: ScmRepoAccess | (string & {});
  /** Clone directory, as returned by `GET …/repositories`. */
  dir: string;
}

/** Converts `ScmRepositoryAccess` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmRepositoryAccessSerializer = {
  parse(json: any, path = "$"): ScmRepositoryAccess {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["access", "dir"]),
      access: ScmRepoAccessSerializer.parse(json["access"], decodePath(path, "access")),
      dir: decodeString(json["dir"], path, "dir"),
    };
  },

  serialize(value: ScmRepositoryAccess): any {
    return {
      ...extraProperties(value, ["access", "dir"]),
      access: ScmRepoAccessSerializer.serialize(value.access),
      dir: value.dir,
    };
  },
};
