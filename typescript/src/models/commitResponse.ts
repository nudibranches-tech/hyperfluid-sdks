// this file is @generated
import { extraProperties } from "../json.js";

export interface CommitResponse {
  sha: string;
}

/** Converts `CommitResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CommitResponseSerializer = {
  parse(json: any): CommitResponse {
    return {
      ...extraProperties(json, ["sha"]),
      sha: json["sha"],
    };
  },

  serialize(value: CommitResponse): any {
    return {
      ...extraProperties(value, ["sha"]),
      sha: value.sha,
    };
  },
};
