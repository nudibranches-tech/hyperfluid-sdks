// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface DiscardRequest {
  /** Repo-relative path to revert (`git checkout -- <path>`). */
  path: string;
}

/** Converts `DiscardRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DiscardRequestSerializer = {
  parse(json: any, path = "$"): DiscardRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["path"]),
      path: decodeString(json["path"], path, "path"),
    };
  },

  serialize(value: DiscardRequest): any {
    return {
      ...extraProperties(value, ["path"]),
      path: value.path,
    };
  },
};
