// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BuildStatus, BuildStatusSerializer } from "./buildStatus.js";
/** The Build a design is read from, as its origin chip names it. */
export interface DesignBuild {
  /** The Change it built, where its tests and log are read; none for a Build of `main`. */
  changeId?: string | null | undefined;
  commitSha: string;
  finishedAt?: Date | null | undefined;
  id: string;
  status: BuildStatus | (string & {});
}

/** Converts `DesignBuild` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignBuildSerializer = {
  parse(json: any, path = "$"): DesignBuild {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "change_id",
        "commit_sha",
        "finished_at",
        "id",
        "status",
      ]),
      changeId:
        json["change_id"] != null
          ? decodeString(json["change_id"], path, "change_id")
          : json["change_id"],
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      id: decodeString(json["id"], path, "id"),
      status: BuildStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: DesignBuild): any {
    return {
      ...extraProperties(value, ["changeId", "commitSha", "finishedAt", "id", "status"]),
      change_id: value.changeId,
      commit_sha: value.commitSha,
      finished_at: value.finishedAt,
      id: value.id,
      status: BuildStatusSerializer.serialize(value.status),
    };
  },
};
