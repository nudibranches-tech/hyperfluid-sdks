// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RedTeamProfile, RedTeamProfileSerializer } from "./redTeamProfile.js";
import { type RedTeamRunState, RedTeamRunStateSerializer } from "./redTeamRunState.js";
import {
  type RedTeamRunSummary,
  RedTeamRunSummarySerializer,
} from "./redTeamRunSummary.js";
import {
  type RedTeamRunTrigger,
  RedTeamRunTriggerSerializer,
} from "./redTeamRunTrigger.js";
/** One tracked run of the repository that stored results. */
export interface RedTeamTrendPoint {
  createdAt: Date;
  finishedAt?: Date | null | undefined;
  profile: RedTeamProfile | (string & {});
  runId: string;
  /**
   * A scoped or diff run covered part of the repository: its counts do
   * not compare with a full run's.
   */
  scoped: boolean;
  sourceCommit?: string | null | undefined;
  status: RedTeamRunState | (string & {});
  summary?: RedTeamRunSummary | null | undefined;
  trigger: RedTeamRunTrigger | (string & {});
}

/** Converts `RedTeamTrendPoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamTrendPointSerializer = {
  parse(json: any, path = "$"): RedTeamTrendPoint {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "finished_at",
        "profile",
        "run_id",
        "scoped",
        "source_commit",
        "status",
        "summary",
        "trigger",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      profile: RedTeamProfileSerializer.parse(
        json["profile"],
        decodePath(path, "profile")
      ),
      runId: decodeString(json["run_id"], path, "run_id"),
      scoped: decodeBoolean(json["scoped"], path, "scoped"),
      sourceCommit:
        json["source_commit"] != null
          ? decodeString(json["source_commit"], path, "source_commit")
          : json["source_commit"],
      status: RedTeamRunStateSerializer.parse(json["status"], decodePath(path, "status")),
      summary:
        json["summary"] != null
          ? RedTeamRunSummarySerializer.parse(
              json["summary"],
              decodePath(path, "summary")
            )
          : json["summary"],
      trigger: RedTeamRunTriggerSerializer.parse(
        json["trigger"],
        decodePath(path, "trigger")
      ),
    };
  },

  serialize(value: RedTeamTrendPoint): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "finishedAt",
        "profile",
        "runId",
        "scoped",
        "sourceCommit",
        "status",
        "summary",
        "trigger",
      ]),
      created_at: value.createdAt,
      finished_at: value.finishedAt,
      profile: RedTeamProfileSerializer.serialize(value.profile),
      run_id: value.runId,
      scoped: value.scoped,
      source_commit: value.sourceCommit,
      status: RedTeamRunStateSerializer.serialize(value.status),
      summary:
        value.summary != null
          ? RedTeamRunSummarySerializer.serialize(value.summary)
          : value.summary,
      trigger: RedTeamRunTriggerSerializer.serialize(value.trigger),
    };
  },
};
