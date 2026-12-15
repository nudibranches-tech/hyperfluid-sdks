// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RunLimitsView, RunLimitsViewSerializer } from "./runLimitsView.js";
import { type RunStageEntry, RunStageEntrySerializer } from "./runStageEntry.js";
import { type RunTimelineBuild, RunTimelineBuildSerializer } from "./runTimelineBuild.js";
import { type RunUsage, RunUsageSerializer } from "./runUsage.js";
import { type YggRunStatus, YggRunStatusSerializer } from "./yggRunStatus.js";
/** `GET …/runs/{id}/timeline`. */
export interface RunTimelineView {
  build?: RunTimelineBuild | null | undefined;
  /** "Build it" (or the instruction): the run was queued. */
  createdAt: Date;
  finishedAt?: Date | null | undefined;
  /** The latest moment anything happened in the run's session or a subagent's. */
  lastActivityAt?: Date | null | undefined;
  limits?: RunLimitsView | null | undefined;
  /** When the Preview of the Change was up on that Build; absent while it is not. */
  previewReadyAt?: Date | null | undefined;
  runId: string;
  /** Each change of status or stage, the oldest first. */
  stages: RunStageEntry[];
  status: YggRunStatus | (string & {});
  usage: RunUsage;
}

/** Converts `RunTimelineView` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunTimelineViewSerializer = {
  parse(json: any, path = "$"): RunTimelineView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "build",
        "created_at",
        "finished_at",
        "last_activity_at",
        "limits",
        "preview_ready_at",
        "run_id",
        "stages",
        "status",
        "usage",
      ]),
      build:
        json["build"] != null
          ? RunTimelineBuildSerializer.parse(json["build"], decodePath(path, "build"))
          : json["build"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      lastActivityAt:
        json["last_activity_at"] != null
          ? decodeDateTime(json["last_activity_at"], path, "last_activity_at")
          : json["last_activity_at"],
      limits:
        json["limits"] != null
          ? RunLimitsViewSerializer.parse(json["limits"], decodePath(path, "limits"))
          : json["limits"],
      previewReadyAt:
        json["preview_ready_at"] != null
          ? decodeDateTime(json["preview_ready_at"], path, "preview_ready_at")
          : json["preview_ready_at"],
      runId: decodeString(json["run_id"], path, "run_id"),
      stages: decodeList(
        json["stages"],
        path,
        "stages",
        (item: any, p: string, i: number) =>
          RunStageEntrySerializer.parse(item, decodePath(p, i))
      ),
      status: YggRunStatusSerializer.parse(json["status"], decodePath(path, "status")),
      usage: RunUsageSerializer.parse(json["usage"], decodePath(path, "usage")),
    };
  },

  serialize(value: RunTimelineView): any {
    return {
      ...extraProperties(value, [
        "build",
        "createdAt",
        "finishedAt",
        "lastActivityAt",
        "limits",
        "previewReadyAt",
        "runId",
        "stages",
        "status",
        "usage",
      ]),
      build:
        value.build != null
          ? RunTimelineBuildSerializer.serialize(value.build)
          : value.build,
      created_at: value.createdAt,
      finished_at: value.finishedAt,
      last_activity_at: value.lastActivityAt,
      limits:
        value.limits != null
          ? RunLimitsViewSerializer.serialize(value.limits)
          : value.limits,
      preview_ready_at: value.previewReadyAt,
      run_id: value.runId,
      stages: value.stages.map((item: any) => RunStageEntrySerializer.serialize(item)),
      status: YggRunStatusSerializer.serialize(value.status),
      usage: RunUsageSerializer.serialize(value.usage),
    };
  },
};
