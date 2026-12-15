// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BuildStatus, BuildStatusSerializer } from "./buildStatus.js";
/** The Build of the commit a run pushed. */
export interface RunTimelineBuild {
  finishedAt?: Date | null | undefined;
  id: string;
  /** Queued: `started_at` is when a runner took it. */
  queuedAt: Date;
  startedAt?: Date | null | undefined;
  status: BuildStatus | (string & {});
}

/** Converts `RunTimelineBuild` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunTimelineBuildSerializer = {
  parse(json: any, path = "$"): RunTimelineBuild {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "finished_at",
        "id",
        "queued_at",
        "started_at",
        "status",
      ]),
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      id: decodeString(json["id"], path, "id"),
      queuedAt: decodeDateTime(json["queued_at"], path, "queued_at"),
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      status: BuildStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: RunTimelineBuild): any {
    return {
      ...extraProperties(value, ["finishedAt", "id", "queuedAt", "startedAt", "status"]),
      finished_at: value.finishedAt,
      id: value.id,
      queued_at: value.queuedAt,
      started_at: value.startedAt,
      status: BuildStatusSerializer.serialize(value.status),
    };
  },
};
