// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RefStatus, RefStatusSerializer } from "./refStatus.js";

export interface UpdateRefRequest {
  attempts: number;
  errorMessage?: string | null | undefined;
  key: string;
  labels?: string[] | undefined;
  lockedAt?: Date | null | undefined;
  /**
   * Lock-ownership guard: when set, the update only applies if the ref is
   * still locked by this run. Protects against a run whose refs were
   * reclaimed (dangling-lock janitor) clobbering the state written by the
   * run that re-claimed them. When `None` the update is unconditional
   * (console/manual actions).
   */
  lockedBy?: string | null | undefined;
  pipelineChecksum: string;
  pipelineId: string;
  status: RefStatus;
}

/** Converts `UpdateRefRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateRefRequestSerializer = {
  parse(json: any, path = "$"): UpdateRefRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attempts",
        "error_message",
        "key",
        "labels",
        "locked_at",
        "locked_by",
        "pipeline_checksum",
        "pipeline_id",
        "status",
      ]),
      attempts: decodeInteger(json["attempts"], path, "attempts"),
      errorMessage:
        json["error_message"] != null
          ? decodeString(json["error_message"], path, "error_message")
          : json["error_message"],
      key: decodeString(json["key"], path, "key"),
      labels:
        json["labels"] != null
          ? decodeList(
              json["labels"],
              path,
              "labels",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      lockedAt:
        json["locked_at"] != null
          ? decodeDateTime(json["locked_at"], path, "locked_at")
          : json["locked_at"],
      lockedBy:
        json["locked_by"] != null
          ? decodeString(json["locked_by"], path, "locked_by")
          : json["locked_by"],
      pipelineChecksum: decodeString(
        json["pipeline_checksum"],
        path,
        "pipeline_checksum"
      ),
      pipelineId: decodeString(json["pipeline_id"], path, "pipeline_id"),
      status: RefStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: UpdateRefRequest): any {
    return {
      ...extraProperties(value, [
        "attempts",
        "errorMessage",
        "key",
        "labels",
        "lockedAt",
        "lockedBy",
        "pipelineChecksum",
        "pipelineId",
        "status",
      ]),
      attempts: value.attempts,
      error_message: value.errorMessage,
      key: value.key,
      labels: value.labels,
      locked_at: value.lockedAt,
      locked_by: value.lockedBy,
      pipeline_checksum: value.pipelineChecksum,
      pipeline_id: value.pipelineId,
      status: RefStatusSerializer.serialize(value.status),
    };
  },
};
