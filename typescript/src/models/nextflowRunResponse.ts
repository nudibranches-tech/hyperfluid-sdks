// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface NextflowRunResponse {
  createdAt: Date;
  exitCode?: number | null | undefined;
  finishedAt?: Date | null | undefined;
  harborId: string;
  id: string;
  launchedBy?: string | null | undefined;
  message?: string | null | undefined;
  name: string;
  nextflowId: string;
  organizationId: string;
  pipeline: string;
  profiles: string[];
  resumeFrom?: string | null | undefined;
  revision?: string | null | undefined;
  sessionId?: string | null | undefined;
  startedAt?: Date | null | undefined;
  status: string;
  updatedAt: Date;
}

/** Converts `NextflowRunResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowRunResponseSerializer = {
  parse(json: any): NextflowRunResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "exit_code",
        "finished_at",
        "harbor_id",
        "id",
        "launched_by",
        "message",
        "name",
        "nextflow_id",
        "organization_id",
        "pipeline",
        "profiles",
        "resume_from",
        "revision",
        "session_id",
        "started_at",
        "status",
        "updated_at",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      exitCode: json["exit_code"],
      finishedAt:
        json["finished_at"] != null
          ? parseDateTime(json["finished_at"])
          : json["finished_at"],
      harborId: json["harbor_id"],
      id: json["id"],
      launchedBy: json["launched_by"],
      message: json["message"],
      name: json["name"],
      nextflowId: json["nextflow_id"],
      organizationId: json["organization_id"],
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
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: NextflowRunResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "exitCode",
        "finishedAt",
        "harborId",
        "id",
        "launchedBy",
        "message",
        "name",
        "nextflowId",
        "organizationId",
        "pipeline",
        "profiles",
        "resumeFrom",
        "revision",
        "sessionId",
        "startedAt",
        "status",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      exit_code: value.exitCode,
      finished_at: value.finishedAt,
      harbor_id: value.harborId,
      id: value.id,
      launched_by: value.launchedBy,
      message: value.message,
      name: value.name,
      nextflow_id: value.nextflowId,
      organization_id: value.organizationId,
      pipeline: value.pipeline,
      profiles: value.profiles,
      resume_from: value.resumeFrom,
      revision: value.revision,
      session_id: value.sessionId,
      started_at: value.startedAt,
      status: value.status,
      updated_at: value.updatedAt,
    };
  },
};
