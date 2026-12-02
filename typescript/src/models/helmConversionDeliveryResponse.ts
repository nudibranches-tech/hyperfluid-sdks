// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionDeliveryOutcome,
  HelmConversionDeliveryOutcomeSerializer,
} from "./helmConversionDeliveryOutcome.js";

export interface HelmConversionDeliveryResponse {
  baseSha?: string | null | undefined;
  branch?: string | null | undefined;
  commitSha?: string | null | undefined;
  outcome: HelmConversionDeliveryOutcome | (string & {});
  pullRequestUrl?: string | null | undefined;
  /** The closed delivery error code, or the gate's reason for a skip. */
  reason?: string | null | undefined;
}

/** Converts `HelmConversionDeliveryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionDeliveryResponseSerializer = {
  parse(json: any, path = "$"): HelmConversionDeliveryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "base_sha",
        "branch",
        "commit_sha",
        "outcome",
        "pull_request_url",
        "reason",
      ]),
      baseSha:
        json["base_sha"] != null
          ? decodeString(json["base_sha"], path, "base_sha")
          : json["base_sha"],
      branch:
        json["branch"] != null
          ? decodeString(json["branch"], path, "branch")
          : json["branch"],
      commitSha:
        json["commit_sha"] != null
          ? decodeString(json["commit_sha"], path, "commit_sha")
          : json["commit_sha"],
      outcome: HelmConversionDeliveryOutcomeSerializer.parse(
        json["outcome"],
        decodePath(path, "outcome")
      ),
      pullRequestUrl:
        json["pull_request_url"] != null
          ? decodeString(json["pull_request_url"], path, "pull_request_url")
          : json["pull_request_url"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
    };
  },

  serialize(value: HelmConversionDeliveryResponse): any {
    return {
      ...extraProperties(value, [
        "baseSha",
        "branch",
        "commitSha",
        "outcome",
        "pullRequestUrl",
        "reason",
      ]),
      base_sha: value.baseSha,
      branch: value.branch,
      commit_sha: value.commitSha,
      outcome: HelmConversionDeliveryOutcomeSerializer.serialize(value.outcome),
      pull_request_url: value.pullRequestUrl,
      reason: value.reason,
    };
  },
};
