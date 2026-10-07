// this file is @generated
import { extraProperties } from "../json.js";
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
  compression: ManagedPostgresqlImportCompression;
  conditions: ManagedPostgresqlImportCondition[];
  error?: string | null | undefined;
  errorCode?: string | null | undefined;
  fileName: string;
  format: ManagedPostgresqlImportFormat;
  jobName?: string | null | undefined;
  objectKey: string;
  phase?: ManagedPostgresqlImportPhase | null | undefined;
  sizeBytes: number;
  startedAt?: string | null | undefined;
  userName: string;
}

/** Converts `ManagedPostgresqlImportCrdResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportCrdResponseSerializer = {
  parse(json: any): ManagedPostgresqlImportCrdResponse {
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
      bucketName: json["bucket_name"],
      clusterName: json["cluster_name"],
      completedAt: json["completed_at"],
      compression: ManagedPostgresqlImportCompressionSerializer.parse(
        json["compression"]
      ),
      conditions: json["conditions"].map((item: any) =>
        ManagedPostgresqlImportConditionSerializer.parse(item)
      ),
      error: json["error"],
      errorCode: json["error_code"],
      fileName: json["file_name"],
      format: ManagedPostgresqlImportFormatSerializer.parse(json["format"]),
      jobName: json["job_name"],
      objectKey: json["object_key"],
      phase:
        json["phase"] != null
          ? ManagedPostgresqlImportPhaseSerializer.parse(json["phase"])
          : json["phase"],
      sizeBytes: json["size_bytes"],
      startedAt: json["started_at"],
      userName: json["user_name"],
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
