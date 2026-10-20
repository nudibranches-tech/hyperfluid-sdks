// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CommitResponse {
  sha: string;
}

/** Converts `CommitResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CommitResponseSerializer = {
  parse(json: any, path = "$"): CommitResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["sha"]),
      sha: decodeString(json["sha"], path, "sha"),
    };
  },

  serialize(value: CommitResponse): any {
    return {
      ...extraProperties(value, ["sha"]),
      sha: value.sha,
    };
  },
};
