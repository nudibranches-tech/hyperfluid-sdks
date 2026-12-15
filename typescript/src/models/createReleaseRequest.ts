// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * `POST products/{product_id}/releases`: a release of `main` up to `commit_sha` (default: the
 * head of `main`).
 */
export interface CreateReleaseRequest {
  commitSha?: string | null | undefined;
}

/** Converts `CreateReleaseRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateReleaseRequestSerializer = {
  parse(json: any, path = "$"): CreateReleaseRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["commit_sha"]),
      commitSha:
        json["commit_sha"] != null
          ? decodeString(json["commit_sha"], path, "commit_sha")
          : json["commit_sha"],
    };
  },

  serialize(value: CreateReleaseRequest): any {
    return {
      ...extraProperties(value, ["commitSha"]),
      commit_sha: value.commitSha,
    };
  },
};
