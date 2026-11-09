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
/**
 * A reference to a file in a storage bucket
 * This reference is created upon scanning a bucket and is used to track the
 * status of the file through the pipeline.
 */
export interface Ref {
  attempts: number;
  createdAt: Date;
  errorMessage?: string | null | undefined;
  key: string;
  /**
   * ARN-style metadata accumulated per step for this ref. Append-only.
   * Format `hf:pipelines:{kind}[:{qualifier}]::{value}` — see
   * `crate::models::labels` for builders. Used by retriable steps to skip
   * already-completed work and by routing steps to record produced paths.
   */
  labels?: string[] | undefined;
  lockedAt?: Date | null | undefined;
  /**
   * The ID of the pipeline run that locked the reference
   * This is used to track the progress of the pipeline run
   * If the pipeline run is unhealthy (missed a heartbeat), the reference
   * will be unlocked and the pipeline run will be considered failed.
   */
  lockedBy?: string | null | undefined;
  pipelineChecksum: string;
  pipelineId: string;
  status: RefStatus | (string & {});
  updatedAt: Date;
}

/** Converts `Ref` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefSerializer = {
  parse(json: any, path = "$"): Ref {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attempts",
        "created_at",
        "error_message",
        "key",
        "labels",
        "locked_at",
        "locked_by",
        "pipeline_checksum",
        "pipeline_id",
        "status",
        "updated_at",
      ]),
      attempts: decodeInteger(json["attempts"], path, "attempts"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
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
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: Ref): any {
    return {
      ...extraProperties(value, [
        "attempts",
        "createdAt",
        "errorMessage",
        "key",
        "labels",
        "lockedAt",
        "lockedBy",
        "pipelineChecksum",
        "pipelineId",
        "status",
        "updatedAt",
      ]),
      attempts: value.attempts,
      created_at: value.createdAt,
      error_message: value.errorMessage,
      key: value.key,
      labels: value.labels,
      locked_at: value.lockedAt,
      locked_by: value.lockedBy,
      pipeline_checksum: value.pipelineChecksum,
      pipeline_id: value.pipelineId,
      status: RefStatusSerializer.serialize(value.status),
      updated_at: value.updatedAt,
    };
  },
};
