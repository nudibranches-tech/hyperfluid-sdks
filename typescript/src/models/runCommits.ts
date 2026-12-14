// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A range of commits of a branch, `base` excluded. */
export interface RunCommits {
  base: string;
  head: string;
}

/** Converts `RunCommits` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunCommitsSerializer = {
  parse(json: any, path = "$"): RunCommits {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["base", "head"]),
      base: decodeString(json["base"], path, "base"),
      head: decodeString(json["head"], path, "head"),
    };
  },

  serialize(value: RunCommits): any {
    return {
      ...extraProperties(value, ["base", "head"]),
      base: value.base,
      head: value.head,
    };
  },
};
