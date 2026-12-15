// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ReleaseStage, ReleaseStageSerializer } from "./releaseStage.js";
import { type ReleaseStatus, ReleaseStatusSerializer } from "./releaseStatus.js";

export interface ReleaseSummary {
  /** The commit of `main` it is made of. */
  commitSha?: string | null | undefined;
  contentHash?: string | null | undefined;
  createdAt: Date;
  createdBy: string;
  id: string;
  /** `N`, cut when the release is made. */
  number?: number | null | undefined;
  /** `N.k`: a patch on release N (S4); 0 for a release. */
  patch: number;
  specVersion: number;
  stage: ReleaseStage | (string & {});
  status: ReleaseStatus | (string & {});
  /** The release that replaced it before it reached Production. */
  supersededBy?: string | null | undefined;
  /** The forge tag on that commit, `<slug>/r<N>`, once it is built. */
  tag?: string | null | undefined;
}

/** Converts `ReleaseSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseSummarySerializer = {
  parse(json: any, path = "$"): ReleaseSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "commit_sha",
        "content_hash",
        "created_at",
        "created_by",
        "id",
        "number",
        "patch",
        "spec_version",
        "stage",
        "status",
        "superseded_by",
        "tag",
      ]),
      commitSha:
        json["commit_sha"] != null
          ? decodeString(json["commit_sha"], path, "commit_sha")
          : json["commit_sha"],
      contentHash:
        json["content_hash"] != null
          ? decodeString(json["content_hash"], path, "content_hash")
          : json["content_hash"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
      id: decodeString(json["id"], path, "id"),
      number:
        json["number"] != null
          ? decodeInteger(json["number"], path, "number")
          : json["number"],
      patch: decodeInteger(json["patch"], path, "patch"),
      specVersion: decodeInteger(json["spec_version"], path, "spec_version"),
      stage: ReleaseStageSerializer.parse(json["stage"], decodePath(path, "stage")),
      status: ReleaseStatusSerializer.parse(json["status"], decodePath(path, "status")),
      supersededBy:
        json["superseded_by"] != null
          ? decodeString(json["superseded_by"], path, "superseded_by")
          : json["superseded_by"],
      tag: json["tag"] != null ? decodeString(json["tag"], path, "tag") : json["tag"],
    };
  },

  serialize(value: ReleaseSummary): any {
    return {
      ...extraProperties(value, [
        "commitSha",
        "contentHash",
        "createdAt",
        "createdBy",
        "id",
        "number",
        "patch",
        "specVersion",
        "stage",
        "status",
        "supersededBy",
        "tag",
      ]),
      commit_sha: value.commitSha,
      content_hash: value.contentHash,
      created_at: value.createdAt,
      created_by: value.createdBy,
      id: value.id,
      number: value.number,
      patch: value.patch,
      spec_version: value.specVersion,
      stage: ReleaseStageSerializer.serialize(value.stage),
      status: ReleaseStatusSerializer.serialize(value.status),
      superseded_by: value.supersededBy,
      tag: value.tag,
    };
  },
};
