// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * A run's DB row plus the fields only the CR carries: the spec's
 * pipeline-execution parameters (never mirrored to the DB) and the status
 * fields the operator writes as the head progresses (read straight off the
 * CR here for the freshest value, ahead of the internal API's next call).
 */
export interface NextflowRunDetailResponse {
  /** Delete intermediate work files on success (CR-only). */
  cleanup?: boolean | null | undefined;
  createdAt: Date;
  exitCode?: number | null | undefined;
  finishedAt?: Date | null | undefined;
  harborId: string;
  /** Head Job name. */
  headJob?: string | null | undefined;
  id: string;
  /** Root of the resume chain: the run whose launch directory this run uses. */
  launchRoot?: string | null | undefined;
  launchedBy?: string | null | undefined;
  message?: string | null | undefined;
  name: string;
  nextflowId: string;
  organizationId: string;
  /** Pipeline parameters as a JSON object (CR-only, not mirrored to the DB). */
  params?: string | null | undefined;
  pipeline: string;
  profiles: string[];
  resumeFrom?: string | null | undefined;
  revision?: string | null | undefined;
  sessionId?: string | null | undefined;
  startedAt?: Date | null | undefined;
  status: string;
  /** Wall-clock ceiling of the head, in minutes (CR-only). */
  timeoutMinutes?: number | null | undefined;
  updatedAt: Date;
}

/** Converts `NextflowRunDetailResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowRunDetailResponseSerializer = {
  parse(json: any, path = "$"): NextflowRunDetailResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cleanup",
        "created_at",
        "exit_code",
        "finished_at",
        "harbor_id",
        "head_job",
        "id",
        "launch_root",
        "launched_by",
        "message",
        "name",
        "nextflow_id",
        "organization_id",
        "params",
        "pipeline",
        "profiles",
        "resume_from",
        "revision",
        "session_id",
        "started_at",
        "status",
        "timeout_minutes",
        "updated_at",
      ]),
      cleanup:
        json["cleanup"] != null
          ? decodeBoolean(json["cleanup"], path, "cleanup")
          : json["cleanup"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      exitCode:
        json["exit_code"] != null
          ? decodeInteger(json["exit_code"], path, "exit_code")
          : json["exit_code"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      headJob:
        json["head_job"] != null
          ? decodeString(json["head_job"], path, "head_job")
          : json["head_job"],
      id: decodeString(json["id"], path, "id"),
      launchRoot:
        json["launch_root"] != null
          ? decodeString(json["launch_root"], path, "launch_root")
          : json["launch_root"],
      launchedBy:
        json["launched_by"] != null
          ? decodeString(json["launched_by"], path, "launched_by")
          : json["launched_by"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      nextflowId: decodeString(json["nextflow_id"], path, "nextflow_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      params:
        json["params"] != null
          ? decodeString(json["params"], path, "params")
          : json["params"],
      pipeline: decodeString(json["pipeline"], path, "pipeline"),
      profiles: decodeList(
        json["profiles"],
        path,
        "profiles",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      resumeFrom:
        json["resume_from"] != null
          ? decodeString(json["resume_from"], path, "resume_from")
          : json["resume_from"],
      revision:
        json["revision"] != null
          ? decodeString(json["revision"], path, "revision")
          : json["revision"],
      sessionId:
        json["session_id"] != null
          ? decodeString(json["session_id"], path, "session_id")
          : json["session_id"],
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      status: decodeString(json["status"], path, "status"),
      timeoutMinutes:
        json["timeout_minutes"] != null
          ? decodeInteger(json["timeout_minutes"], path, "timeout_minutes")
          : json["timeout_minutes"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: NextflowRunDetailResponse): any {
    return {
      ...extraProperties(value, [
        "cleanup",
        "createdAt",
        "exitCode",
        "finishedAt",
        "harborId",
        "headJob",
        "id",
        "launchRoot",
        "launchedBy",
        "message",
        "name",
        "nextflowId",
        "organizationId",
        "params",
        "pipeline",
        "profiles",
        "resumeFrom",
        "revision",
        "sessionId",
        "startedAt",
        "status",
        "timeoutMinutes",
        "updatedAt",
      ]),
      cleanup: value.cleanup,
      created_at: value.createdAt,
      exit_code: value.exitCode,
      finished_at: value.finishedAt,
      harbor_id: value.harborId,
      head_job: value.headJob,
      id: value.id,
      launch_root: value.launchRoot,
      launched_by: value.launchedBy,
      message: value.message,
      name: value.name,
      nextflow_id: value.nextflowId,
      organization_id: value.organizationId,
      params: value.params,
      pipeline: value.pipeline,
      profiles: value.profiles,
      resume_from: value.resumeFrom,
      revision: value.revision,
      session_id: value.sessionId,
      started_at: value.startedAt,
      status: value.status,
      timeout_minutes: value.timeoutMinutes,
      updated_at: value.updatedAt,
    };
  },
};
