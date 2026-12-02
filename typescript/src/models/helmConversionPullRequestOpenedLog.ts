// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface HelmConversionPullRequestOpenedLog {
  baseBranch: string;
  baseSha?: string | null | undefined;
  branch: string;
  commitSha: string;
  harborId: string;
  pullRequestUrl: string;
  remoteUrl: string;
  requester: string;
  runId: string;
  writeSecretId?: string | null | undefined;
}

/** Converts `HelmConversionPullRequestOpenedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionPullRequestOpenedLogSerializer = {
  parse(json: any, path = "$"): HelmConversionPullRequestOpenedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "base_branch",
        "base_sha",
        "branch",
        "commit_sha",
        "harbor_id",
        "pull_request_url",
        "remote_url",
        "requester",
        "run_id",
        "write_secret_id",
      ]),
      baseBranch: decodeString(json["base_branch"], path, "base_branch"),
      baseSha:
        json["base_sha"] != null
          ? decodeString(json["base_sha"], path, "base_sha")
          : json["base_sha"],
      branch: decodeString(json["branch"], path, "branch"),
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      pullRequestUrl: decodeString(json["pull_request_url"], path, "pull_request_url"),
      remoteUrl: decodeString(json["remote_url"], path, "remote_url"),
      requester: decodeString(json["requester"], path, "requester"),
      runId: decodeString(json["run_id"], path, "run_id"),
      writeSecretId:
        json["write_secret_id"] != null
          ? decodeString(json["write_secret_id"], path, "write_secret_id")
          : json["write_secret_id"],
    };
  },

  serialize(value: HelmConversionPullRequestOpenedLog): any {
    return {
      ...extraProperties(value, [
        "baseBranch",
        "baseSha",
        "branch",
        "commitSha",
        "harborId",
        "pullRequestUrl",
        "remoteUrl",
        "requester",
        "runId",
        "writeSecretId",
      ]),
      base_branch: value.baseBranch,
      base_sha: value.baseSha,
      branch: value.branch,
      commit_sha: value.commitSha,
      harbor_id: value.harborId,
      pull_request_url: value.pullRequestUrl,
      remote_url: value.remoteUrl,
      requester: value.requester,
      run_id: value.runId,
      write_secret_id: value.writeSecretId,
    };
  },
};
