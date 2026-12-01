// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface CodePullRequestRequest {
  body?: string | null | undefined;
  /**
   * Open it as a draft (GitHub draft; `Draft:` title on GitLab, `WIP:` on
   * Forgejo).
   */
  draft?: boolean | null | undefined;
  /** The repository name; absent = the primary (first) one. */
  repository?: string | null | undefined;
  /**
   * Defaults to the session title. Also the message of the commit that
   * takes the uncommitted work.
   */
  title?: string | null | undefined;
}

/** Converts `CodePullRequestRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodePullRequestRequestSerializer = {
  parse(json: any, path = "$"): CodePullRequestRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body", "draft", "repository", "title"]),
      body:
        json["body"] != null ? decodeString(json["body"], path, "body") : json["body"],
      draft:
        json["draft"] != null
          ? decodeBoolean(json["draft"], path, "draft")
          : json["draft"],
      repository:
        json["repository"] != null
          ? decodeString(json["repository"], path, "repository")
          : json["repository"],
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
    };
  },

  serialize(value: CodePullRequestRequest): any {
    return {
      ...extraProperties(value, ["body", "draft", "repository", "title"]),
      body: value.body,
      draft: value.draft,
      repository: value.repository,
      title: value.title,
    };
  },
};
