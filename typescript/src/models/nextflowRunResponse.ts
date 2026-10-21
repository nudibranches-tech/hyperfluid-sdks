// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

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
  parse(json: any, path = "$"): NextflowRunResponse {
    decodeObject(json, path);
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
      id: decodeString(json["id"], path, "id"),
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
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
