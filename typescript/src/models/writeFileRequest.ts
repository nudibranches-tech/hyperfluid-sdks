// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface WriteFileRequest {
  /**
   * Hash the client loaded. The write is rejected with 409 if the on-disk file
   * has diverged since (the agent or terminal edited it). Omit to force-write.
   */
  baseHash?: string | null | undefined;
  content: string;
  /**
   * Create a NEW file: the write is rejected with 409 when anything already
   * exists at `path`, so "new file" in the tree can never clobber a file the
   * listing does not show (an ignored `.env`, say).
   */
  createOnly?: boolean | undefined;
  path: string;
  /**
   * Clone directory of the repository `path` is relative to. Absent = the
   * primary repository.
   */
  repo?: string | null | undefined;
}

/** Converts `WriteFileRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const WriteFileRequestSerializer = {
  parse(json: any, path = "$"): WriteFileRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["base_hash", "content", "create_only", "path", "repo"]),
      baseHash:
        json["base_hash"] != null
          ? decodeString(json["base_hash"], path, "base_hash")
          : json["base_hash"],
      content: decodeString(json["content"], path, "content"),
      createOnly:
        json["create_only"] != null
          ? decodeBoolean(json["create_only"], path, "create_only")
          : undefined,
      path: decodeString(json["path"], path, "path"),
      repo:
        json["repo"] != null ? decodeString(json["repo"], path, "repo") : json["repo"],
    };
  },

  serialize(value: WriteFileRequest): any {
    return {
      ...extraProperties(value, ["baseHash", "content", "createOnly", "path", "repo"]),
      base_hash: value.baseHash,
      content: value.content,
      create_only: value.createOnly,
      path: value.path,
      repo: value.repo,
    };
  },
};
