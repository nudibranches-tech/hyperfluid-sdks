// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface PinRequest {
  /** Why, in the person's words: asked on a Return, kept in the pin ledger. */
  reason?: string | null | undefined;
  releaseId: string;
  /** Production only: the `content_hash` of the release the reviewer read. */
  reviewedHash?: string | null | undefined;
}

/** Converts `PinRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PinRequestSerializer = {
  parse(json: any, path = "$"): PinRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason", "release_id", "reviewed_hash"]),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      releaseId: decodeString(json["release_id"], path, "release_id"),
      reviewedHash:
        json["reviewed_hash"] != null
          ? decodeString(json["reviewed_hash"], path, "reviewed_hash")
          : json["reviewed_hash"],
    };
  },

  serialize(value: PinRequest): any {
    return {
      ...extraProperties(value, ["reason", "releaseId", "reviewedHash"]),
      reason: value.reason,
      release_id: value.releaseId,
      reviewed_hash: value.reviewedHash,
    };
  },
};
