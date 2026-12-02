// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface HelmConversionPullRequestsConsentLog {
  allow: boolean;
  harborId: string;
  repositoryId: string;
}

/** Converts `HelmConversionPullRequestsConsentLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionPullRequestsConsentLogSerializer = {
  parse(json: any, path = "$"): HelmConversionPullRequestsConsentLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allow", "harbor_id", "repository_id"]),
      allow: decodeBoolean(json["allow"], path, "allow"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
    };
  },

  serialize(value: HelmConversionPullRequestsConsentLog): any {
    return {
      ...extraProperties(value, ["allow", "harborId", "repositoryId"]),
      allow: value.allow,
      harbor_id: value.harborId,
      repository_id: value.repositoryId,
    };
  },
};
