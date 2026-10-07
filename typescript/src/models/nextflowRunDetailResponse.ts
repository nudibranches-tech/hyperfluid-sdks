// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  parse(json: any): NextflowRunDetailResponse {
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
      cleanup: json["cleanup"],
      createdAt: parseDateTime(json["created_at"]),
      exitCode: json["exit_code"],
      finishedAt:
        json["finished_at"] != null
          ? parseDateTime(json["finished_at"])
          : json["finished_at"],
      harborId: json["harbor_id"],
      headJob: json["head_job"],
      id: json["id"],
      launchRoot: json["launch_root"],
      launchedBy: json["launched_by"],
      message: json["message"],
      name: json["name"],
      nextflowId: json["nextflow_id"],
      organizationId: json["organization_id"],
      params: json["params"],
      pipeline: json["pipeline"],
      profiles: json["profiles"],
      resumeFrom: json["resume_from"],
      revision: json["revision"],
      sessionId: json["session_id"],
      startedAt:
        json["started_at"] != null
          ? parseDateTime(json["started_at"])
          : json["started_at"],
      status: json["status"],
      timeoutMinutes: json["timeout_minutes"],
      updatedAt: parseDateTime(json["updated_at"]),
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
