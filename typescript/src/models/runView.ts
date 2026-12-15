// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RunCommits, RunCommitsSerializer } from "./runCommits.js";
import { type RunError, RunErrorSerializer } from "./runError.js";
import { type RunStage, RunStageSerializer } from "./runStage.js";
import { type RunStep, RunStepSerializer } from "./runStep.js";
import { type TranscriptMeta, TranscriptMetaSerializer } from "./transcriptMeta.js";
import { type YggRunStatus, YggRunStatusSerializer } from "./yggRunStatus.js";
/** A run as the Change and the Timeline show it. */
export interface RunView {
  attempt: number;
  changeId: string;
  /**
   * The Hyperfluid Code session the Builder works in (its id is the run's own): every member of
   * the environment who may read Code sessions watches it live, and the run's owner, who owns
   * it, may steer it. Absent before the session starts and once it was deleted; the transcript
   * of a finished run is its stored snapshot (`GET …/runs/{id}/transcript`).
   */
  codeSessionId?: string | null | undefined;
  commits?: RunCommits | null | undefined;
  /** What the run cost, in millionths of a US dollar, when the provider says. */
  costMicros?: number | null | undefined;
  createdAt: Date;
  error?: RunError | null | undefined;
  /** The usual length of the current stage on this product, from its last runs. */
  etaSeconds?: number | null | undefined;
  finishedAt?: Date | null | undefined;
  id: string;
  model?: string | null | undefined;
  note?: string | null | undefined;
  /**
   * The run succeeded without sending code: the agent found that the code already does what
   * its Tasks ask, and says why in `summary`. Its Tasks are done.
   */
  nothingToChange: boolean;
  /** The person the run acts for, and who pressed Build. */
  ownerId: string;
  /** The person's Spec edits the agent rebased over before it pushed. */
  rebasedOver: number;
  /** The agent's conversation in that session (opencode's id), while the run is active. */
  sessionId?: string | null | undefined;
  stage?: (RunStage | (string & {})) | null | undefined;
  /** When the current stage began: the elapsed time of the stage. */
  stageSince?: Date | null | undefined;
  startedAt?: Date | null | undefined;
  status: YggRunStatus | (string & {});
  /** From the agent's own todo list: "Writing code (k of n steps)". */
  steps: RunStep[];
  /** What the agent says it did, and the assumptions it made instead of asking. */
  summary?: string | null | undefined;
  /** The Tasks the run carries, by key. */
  taskKeys: string[];
  tokensIn: number;
  tokensOut: number;
  transcript?: TranscriptMeta | null | undefined;
  /**
   * The run waits for room in this environment: what the scheduler or the owner's cap says, in
   * a few words ("0/3 nodes: Insufficient cpu"). Absent while nothing waits.
   */
  waiting?: string | null | undefined;
  /** Since when it waits for room. */
  waitingSince?: Date | null | undefined;
}

/** Converts `RunView` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunViewSerializer = {
  parse(json: any, path = "$"): RunView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attempt",
        "change_id",
        "code_session_id",
        "commits",
        "cost_micros",
        "created_at",
        "error",
        "eta_seconds",
        "finished_at",
        "id",
        "model",
        "note",
        "nothing_to_change",
        "owner_id",
        "rebased_over",
        "session_id",
        "stage",
        "stage_since",
        "started_at",
        "status",
        "steps",
        "summary",
        "task_keys",
        "tokens_in",
        "tokens_out",
        "transcript",
        "waiting",
        "waiting_since",
      ]),
      attempt: decodeInteger(json["attempt"], path, "attempt"),
      changeId: decodeString(json["change_id"], path, "change_id"),
      codeSessionId:
        json["code_session_id"] != null
          ? decodeString(json["code_session_id"], path, "code_session_id")
          : json["code_session_id"],
      commits:
        json["commits"] != null
          ? RunCommitsSerializer.parse(json["commits"], decodePath(path, "commits"))
          : json["commits"],
      costMicros:
        json["cost_micros"] != null
          ? decodeInteger(json["cost_micros"], path, "cost_micros")
          : json["cost_micros"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      error:
        json["error"] != null
          ? RunErrorSerializer.parse(json["error"], decodePath(path, "error"))
          : json["error"],
      etaSeconds:
        json["eta_seconds"] != null
          ? decodeInteger(json["eta_seconds"], path, "eta_seconds")
          : json["eta_seconds"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      id: decodeString(json["id"], path, "id"),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
      nothingToChange: decodeBoolean(
        json["nothing_to_change"],
        path,
        "nothing_to_change"
      ),
      ownerId: decodeString(json["owner_id"], path, "owner_id"),
      rebasedOver: decodeInteger(json["rebased_over"], path, "rebased_over"),
      sessionId:
        json["session_id"] != null
          ? decodeString(json["session_id"], path, "session_id")
          : json["session_id"],
      stage:
        json["stage"] != null
          ? RunStageSerializer.parse(json["stage"], decodePath(path, "stage"))
          : json["stage"],
      stageSince:
        json["stage_since"] != null
          ? decodeDateTime(json["stage_since"], path, "stage_since")
          : json["stage_since"],
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      status: YggRunStatusSerializer.parse(json["status"], decodePath(path, "status")),
      steps: decodeList(json["steps"], path, "steps", (item: any, p: string, i: number) =>
        RunStepSerializer.parse(item, decodePath(p, i))
      ),
      summary:
        json["summary"] != null
          ? decodeString(json["summary"], path, "summary")
          : json["summary"],
      taskKeys: decodeList(
        json["task_keys"],
        path,
        "task_keys",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      tokensIn: decodeInteger(json["tokens_in"], path, "tokens_in"),
      tokensOut: decodeInteger(json["tokens_out"], path, "tokens_out"),
      transcript:
        json["transcript"] != null
          ? TranscriptMetaSerializer.parse(
              json["transcript"],
              decodePath(path, "transcript")
            )
          : json["transcript"],
      waiting:
        json["waiting"] != null
          ? decodeString(json["waiting"], path, "waiting")
          : json["waiting"],
      waitingSince:
        json["waiting_since"] != null
          ? decodeDateTime(json["waiting_since"], path, "waiting_since")
          : json["waiting_since"],
    };
  },

  serialize(value: RunView): any {
    return {
      ...extraProperties(value, [
        "attempt",
        "changeId",
        "codeSessionId",
        "commits",
        "costMicros",
        "createdAt",
        "error",
        "etaSeconds",
        "finishedAt",
        "id",
        "model",
        "note",
        "nothingToChange",
        "ownerId",
        "rebasedOver",
        "sessionId",
        "stage",
        "stageSince",
        "startedAt",
        "status",
        "steps",
        "summary",
        "taskKeys",
        "tokensIn",
        "tokensOut",
        "transcript",
        "waiting",
        "waitingSince",
      ]),
      attempt: value.attempt,
      change_id: value.changeId,
      code_session_id: value.codeSessionId,
      commits:
        value.commits != null
          ? RunCommitsSerializer.serialize(value.commits)
          : value.commits,
      cost_micros: value.costMicros,
      created_at: value.createdAt,
      error:
        value.error != null ? RunErrorSerializer.serialize(value.error) : value.error,
      eta_seconds: value.etaSeconds,
      finished_at: value.finishedAt,
      id: value.id,
      model: value.model,
      note: value.note,
      nothing_to_change: value.nothingToChange,
      owner_id: value.ownerId,
      rebased_over: value.rebasedOver,
      session_id: value.sessionId,
      stage:
        value.stage != null ? RunStageSerializer.serialize(value.stage) : value.stage,
      stage_since: value.stageSince,
      started_at: value.startedAt,
      status: YggRunStatusSerializer.serialize(value.status),
      steps: value.steps.map((item: any) => RunStepSerializer.serialize(item)),
      summary: value.summary,
      task_keys: value.taskKeys,
      tokens_in: value.tokensIn,
      tokens_out: value.tokensOut,
      transcript:
        value.transcript != null
          ? TranscriptMetaSerializer.serialize(value.transcript)
          : value.transcript,
      waiting: value.waiting,
      waiting_since: value.waitingSince,
    };
  },
};
