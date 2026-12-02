// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";
/** `PUT /repositories/{repository_id}/pull-requests`. */
export interface HelmConversionPullRequestsRequest {
  allow: boolean;
}

/** Converts `HelmConversionPullRequestsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionPullRequestsRequestSerializer = {
  parse(json: any, path = "$"): HelmConversionPullRequestsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allow"]),
      allow: decodeBoolean(json["allow"], path, "allow"),
    };
  },

  serialize(value: HelmConversionPullRequestsRequest): any {
    return {
      ...extraProperties(value, ["allow"]),
      allow: value.allow,
    };
  },
};
