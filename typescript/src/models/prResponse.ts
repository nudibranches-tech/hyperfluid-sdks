// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface PrResponse {
  /** Branch the changes were pushed to. */
  branch: string;
  /**
   * PR number, parsed from the URL (`…/pull/{number}`, `…/pulls/{number}`, or
   * `…/-/merge_requests/{number}`, which on GitLab is the per-project `iid`).
   * `None` when the forge answered with a URL in an unexpected shape.
   */
  number?: number | null | undefined;
  /**
   * PR state at creation time. Always `OPEN` for a freshly created PR; the
   * live state is fetched separately via the PR list.
   */
  state: string;
  /**
   * Web URL of the pull request the pod opened, or of the merge request on
   * GitLab.
   */
  url: string;
}

/** Converts `PrResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrResponseSerializer = {
  parse(json: any, path = "$"): PrResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["branch", "number", "state", "url"]),
      branch: decodeString(json["branch"], path, "branch"),
      number:
        json["number"] != null
          ? decodeInteger(json["number"], path, "number")
          : json["number"],
      state: decodeString(json["state"], path, "state"),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: PrResponse): any {
    return {
      ...extraProperties(value, ["branch", "number", "state", "url"]),
      branch: value.branch,
      number: value.number,
      state: value.state,
      url: value.url,
    };
  },
};
