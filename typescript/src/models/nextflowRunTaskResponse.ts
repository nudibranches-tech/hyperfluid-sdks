// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * One task pod of a `NextflowRun` - a pod `nf-k8s` created for one process
 * invocation, labelled with the run (ADR-0050 §3).
 */
export interface NextflowRunTaskResponse {
  /** Exit status of the task's container, once it has terminated. */
  exitCode?: number | null | undefined;
  finishedAt?: Date | null | undefined;
  /**
   * Termination message, same fallback as `reason` (for `Unschedulable`,
   * the scheduler's own message), capped at [`MAX_TASK_MESSAGE_BYTES`].
   */
  message?: string | null | undefined;
  name: string;
  node?: string | null | undefined;
  /** Pod phase, or `Terminating` while a deletion is pending. */
  phase: string;
  /** `nextflow.io/processName`, when the pod carries it. */
  process?: string | null | undefined;
  /**
   * Brief termination reason (`OOMKilled`, `Error`, …) from the
   * container's own terminated state, or - when the container never ran
   * at all - from the pod's own status (`DeadlineExceeded`, `Evicted`).
   * A Pending pod the scheduler cannot place reports `Unschedulable`.
   */
  reason?: string | null | undefined;
  startedAt?: Date | null | undefined;
  /** `nextflow.io/taskName`, when the pod carries it. */
  taskName?: string | null | undefined;
}

/** Converts `NextflowRunTaskResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowRunTaskResponseSerializer = {
  parse(json: any, path = "$"): NextflowRunTaskResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "exit_code",
        "finished_at",
        "message",
        "name",
        "node",
        "phase",
        "process",
        "reason",
        "started_at",
        "task_name",
      ]),
      exitCode:
        json["exit_code"] != null
          ? decodeInteger(json["exit_code"], path, "exit_code")
          : json["exit_code"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      node:
        json["node"] != null ? decodeString(json["node"], path, "node") : json["node"],
      phase: decodeString(json["phase"], path, "phase"),
      process:
        json["process"] != null
          ? decodeString(json["process"], path, "process")
          : json["process"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      taskName:
        json["task_name"] != null
          ? decodeString(json["task_name"], path, "task_name")
          : json["task_name"],
    };
  },

  serialize(value: NextflowRunTaskResponse): any {
    return {
      ...extraProperties(value, [
        "exitCode",
        "finishedAt",
        "message",
        "name",
        "node",
        "phase",
        "process",
        "reason",
        "startedAt",
        "taskName",
      ]),
      exit_code: value.exitCode,
      finished_at: value.finishedAt,
      message: value.message,
      name: value.name,
      node: value.node,
      phase: value.phase,
      process: value.process,
      reason: value.reason,
      started_at: value.startedAt,
      task_name: value.taskName,
    };
  },
};
