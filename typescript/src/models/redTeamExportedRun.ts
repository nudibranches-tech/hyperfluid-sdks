// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type RedTeamLineage, RedTeamLineageSerializer } from "./redTeamLineage.js";
import { type RedTeamProfile, RedTeamProfileSerializer } from "./redTeamProfile.js";
import { type RedTeamRunState, RedTeamRunStateSerializer } from "./redTeamRunState.js";
/** The run, as the JSON export describes it. */
export interface RedTeamExportedRun {
  createdAt: Date;
  finishedAt?: Date | null | undefined;
  /** The ref the run audited: the requester's, else the tracked one. */
  gitRef: string;
  harborId: string;
  id: string;
  lineage: RedTeamLineage | (string & {});
  profile: RedTeamProfile | (string & {});
  repositoryId: string;
  repositoryUrl: string;
  skillCommit?: string | null | undefined;
  sourceCommit?: string | null | undefined;
  status: RedTeamRunState | (string & {});
}

/** Converts `RedTeamExportedRun` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamExportedRunSerializer = {
  parse(json: any, path = "$"): RedTeamExportedRun {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "finished_at",
        "git_ref",
        "harbor_id",
        "id",
        "lineage",
        "profile",
        "repository_id",
        "repository_url",
        "skill_commit",
        "source_commit",
        "status",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      gitRef: decodeString(json["git_ref"], path, "git_ref"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      lineage: RedTeamLineageSerializer.parse(
        json["lineage"],
        decodePath(path, "lineage")
      ),
      profile: RedTeamProfileSerializer.parse(
        json["profile"],
        decodePath(path, "profile")
      ),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      repositoryUrl: decodeString(json["repository_url"], path, "repository_url"),
      skillCommit:
        json["skill_commit"] != null
          ? decodeString(json["skill_commit"], path, "skill_commit")
          : json["skill_commit"],
      sourceCommit:
        json["source_commit"] != null
          ? decodeString(json["source_commit"], path, "source_commit")
          : json["source_commit"],
      status: RedTeamRunStateSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: RedTeamExportedRun): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "finishedAt",
        "gitRef",
        "harborId",
        "id",
        "lineage",
        "profile",
        "repositoryId",
        "repositoryUrl",
        "skillCommit",
        "sourceCommit",
        "status",
      ]),
      created_at: value.createdAt,
      finished_at: value.finishedAt,
      git_ref: value.gitRef,
      harbor_id: value.harborId,
      id: value.id,
      lineage: RedTeamLineageSerializer.serialize(value.lineage),
      profile: RedTeamProfileSerializer.serialize(value.profile),
      repository_id: value.repositoryId,
      repository_url: value.repositoryUrl,
      skill_commit: value.skillCommit,
      source_commit: value.sourceCommit,
      status: RedTeamRunStateSerializer.serialize(value.status),
    };
  },
};
