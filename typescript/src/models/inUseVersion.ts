// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type VersionFacts, VersionFactsSerializer } from "./versionFacts.js";
/** The version Production runs, as the rules compared against it. */
export interface InUseVersion {
  commitSha: string;
  facts: VersionFacts;
  releaseId: string;
}

/** Converts `InUseVersion` values from (`parse`) and to (`serialize`) their JSON form. */
export const InUseVersionSerializer = {
  parse(json: any, path = "$"): InUseVersion {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["commit_sha", "facts", "release_id"]),
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      facts: VersionFactsSerializer.parse(json["facts"], decodePath(path, "facts")),
      releaseId: decodeString(json["release_id"], path, "release_id"),
    };
  },

  serialize(value: InUseVersion): any {
    return {
      ...extraProperties(value, ["commitSha", "facts", "releaseId"]),
      commit_sha: value.commitSha,
      facts: VersionFactsSerializer.serialize(value.facts),
      release_id: value.releaseId,
    };
  },
};
