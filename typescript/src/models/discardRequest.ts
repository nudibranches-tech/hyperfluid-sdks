// this file is @generated
import { extraProperties } from "../json.js";

export interface DiscardRequest {
  /** Repo-relative path to revert (`git checkout -- <path>`). */
  path: string;
}

/** Converts `DiscardRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DiscardRequestSerializer = {
  parse(json: any): DiscardRequest {
    return {
      ...extraProperties(json, ["path"]),
      path: json["path"],
    };
  },

  serialize(value: DiscardRequest): any {
    return {
      ...extraProperties(value, ["path"]),
      path: value.path,
    };
  },
};
