// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface CodePullRequestResponse {
  /** The working branch that was pushed. */
  branch: string;
  number?: number | null | undefined;
  repository: string;
  url: string;
}

/** Converts `CodePullRequestResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodePullRequestResponseSerializer = {
  parse(json: any, path = "$"): CodePullRequestResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["branch", "number", "repository", "url"]),
      branch: decodeString(json["branch"], path, "branch"),
      number:
        json["number"] != null
          ? decodeInteger(json["number"], path, "number")
          : json["number"],
      repository: decodeString(json["repository"], path, "repository"),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: CodePullRequestResponse): any {
    return {
      ...extraProperties(value, ["branch", "number", "repository", "url"]),
      branch: value.branch,
      number: value.number,
      repository: value.repository,
      url: value.url,
    };
  },
};
