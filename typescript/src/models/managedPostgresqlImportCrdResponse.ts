// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ManagedPostgresqlImportCompression,
  ManagedPostgresqlImportCompressionSerializer,
} from "./managedPostgresqlImportCompression.js";
import {
  type ManagedPostgresqlImportCondition,
  ManagedPostgresqlImportConditionSerializer,
} from "./managedPostgresqlImportCondition.js";
import {
  type ManagedPostgresqlImportFormat,
  ManagedPostgresqlImportFormatSerializer,
} from "./managedPostgresqlImportFormat.js";
import {
  type ManagedPostgresqlImportPhase,
  ManagedPostgresqlImportPhaseSerializer,
} from "./managedPostgresqlImportPhase.js";

export interface ManagedPostgresqlImportCrdResponse {
  bucketName: string;
  clusterName: string;
  completedAt?: string | null | undefined;
  compression: ManagedPostgresqlImportCompression | (string & {});
  conditions: ManagedPostgresqlImportCondition[];
  error?: string | null | undefined;
  errorCode?: string | null | undefined;
  fileName: string;
  format: ManagedPostgresqlImportFormat | (string & {});
  jobName?: string | null | undefined;
  objectKey: string;
  phase?: (ManagedPostgresqlImportPhase | (string & {})) | null | undefined;
  sizeBytes: number;
  startedAt?: string | null | undefined;
  userName: string;
}

/** Converts `ManagedPostgresqlImportCrdResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportCrdResponseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportCrdResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "cluster_name",
        "completed_at",
        "compression",
        "conditions",
        "error",
        "error_code",
        "file_name",
        "format",
        "job_name",
        "object_key",
        "phase",
        "size_bytes",
        "started_at",
        "user_name",
      ]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      clusterName: decodeString(json["cluster_name"], path, "cluster_name"),
      completedAt:
        json["completed_at"] != null
          ? decodeString(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      compression: ManagedPostgresqlImportCompressionSerializer.parse(
        json["compression"],
        decodePath(path, "compression")
      ),
      conditions: decodeList(
        json["conditions"],
        path,
        "conditions",
        (item: any, p: string, i: number) =>
          ManagedPostgresqlImportConditionSerializer.parse(item, decodePath(p, i))
      ),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      errorCode:
        json["error_code"] != null
          ? decodeString(json["error_code"], path, "error_code")
          : json["error_code"],
      fileName: decodeString(json["file_name"], path, "file_name"),
      format: ManagedPostgresqlImportFormatSerializer.parse(
        json["format"],
        decodePath(path, "format")
      ),
      jobName:
        json["job_name"] != null
          ? decodeString(json["job_name"], path, "job_name")
          : json["job_name"],
      objectKey: decodeString(json["object_key"], path, "object_key"),
      phase:
        json["phase"] != null
          ? ManagedPostgresqlImportPhaseSerializer.parse(
              json["phase"],
              decodePath(path, "phase")
            )
          : json["phase"],
      sizeBytes: decodeInteger(json["size_bytes"], path, "size_bytes"),
      startedAt:
        json["started_at"] != null
          ? decodeString(json["started_at"], path, "started_at")
          : json["started_at"],
      userName: decodeString(json["user_name"], path, "user_name"),
    };
  },

  serialize(value: ManagedPostgresqlImportCrdResponse): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "clusterName",
        "completedAt",
        "compression",
        "conditions",
        "error",
        "errorCode",
        "fileName",
        "format",
        "jobName",
        "objectKey",
        "phase",
        "sizeBytes",
        "startedAt",
        "userName",
      ]),
      bucket_name: value.bucketName,
      cluster_name: value.clusterName,
      completed_at: value.completedAt,
      compression: ManagedPostgresqlImportCompressionSerializer.serialize(
        value.compression
      ),
      conditions: value.conditions.map((item: any) =>
        ManagedPostgresqlImportConditionSerializer.serialize(item)
      ),
      error: value.error,
      error_code: value.errorCode,
      file_name: value.fileName,
      format: ManagedPostgresqlImportFormatSerializer.serialize(value.format),
      job_name: value.jobName,
      object_key: value.objectKey,
      phase:
        value.phase != null
          ? ManagedPostgresqlImportPhaseSerializer.serialize(value.phase)
          : value.phase,
      size_bytes: value.sizeBytes,
      started_at: value.startedAt,
      user_name: value.userName,
    };
  },
};
