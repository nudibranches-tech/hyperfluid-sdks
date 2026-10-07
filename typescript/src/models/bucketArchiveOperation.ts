// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ArchiveFileType, ArchiveFileTypeSerializer } from "./archiveFileType.js";
import {
  type ArchiveOperationStatus,
  ArchiveOperationStatusSerializer,
} from "./archiveOperationStatus.js";
import {
  type ArchiveOperationType,
  ArchiveOperationTypeSerializer,
} from "./archiveOperationType.js";
import { type DedupingStrategy, DedupingStrategySerializer } from "./dedupingStrategy.js";

export interface BucketArchiveOperation {
  /** The bucket the operation acts on: export source / import target. */
  bucketName: string;
  createdAt: Date;
  dedupingStrategy?: DedupingStrategy | null | undefined;
  /** The staging bucket holding the archive object: export destination / import source. */
  destinationBucketName: string;
  errorMessage?: string | null | undefined;
  /** The name of the archive file */
  fileName: string;
  /** The path of the archive file */
  filePath?: string | null | undefined;
  /** The size of the archive file */
  fileSize?: number | null | undefined;
  fileType: ArchiveFileType;
  /** The Harbor owning both the operated bucket and the staging bucket. */
  harborId: string;
  id: string;
  operationType: ArchiveOperationType;
  organizationId: string;
  /**
   * If the operation is an import, the prefix to add to all files when extracting the archive
   * If the operation is an export, the prefix to filter which files to include in the export (only files matching this prefix will be exported)
   */
  prefix?: string | null | undefined;
  status: ArchiveOperationStatus;
  /** Whether to strip the prefix from file paths when creating the archive (export only) */
  stripPrefix: boolean;
  updatedAt: Date;
}

/** Converts `BucketArchiveOperation` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketArchiveOperationSerializer = {
  parse(json: any): BucketArchiveOperation {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "created_at",
        "deduping_strategy",
        "destination_bucket_name",
        "error_message",
        "file_name",
        "file_path",
        "file_size",
        "file_type",
        "harbor_id",
        "id",
        "operation_type",
        "organization_id",
        "prefix",
        "status",
        "strip_prefix",
        "updated_at",
      ]),
      bucketName: json["bucket_name"],
      createdAt: parseDateTime(json["created_at"]),
      dedupingStrategy:
        json["deduping_strategy"] != null
          ? DedupingStrategySerializer.parse(json["deduping_strategy"])
          : json["deduping_strategy"],
      destinationBucketName: json["destination_bucket_name"],
      errorMessage: json["error_message"],
      fileName: json["file_name"],
      filePath: json["file_path"],
      fileSize: json["file_size"],
      fileType: ArchiveFileTypeSerializer.parse(json["file_type"]),
      harborId: json["harbor_id"],
      id: json["id"],
      operationType: ArchiveOperationTypeSerializer.parse(json["operation_type"]),
      organizationId: json["organization_id"],
      prefix: json["prefix"],
      status: ArchiveOperationStatusSerializer.parse(json["status"]),
      stripPrefix: json["strip_prefix"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: BucketArchiveOperation): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "createdAt",
        "dedupingStrategy",
        "destinationBucketName",
        "errorMessage",
        "fileName",
        "filePath",
        "fileSize",
        "fileType",
        "harborId",
        "id",
        "operationType",
        "organizationId",
        "prefix",
        "status",
        "stripPrefix",
        "updatedAt",
      ]),
      bucket_name: value.bucketName,
      created_at: value.createdAt,
      deduping_strategy:
        value.dedupingStrategy != null
          ? DedupingStrategySerializer.serialize(value.dedupingStrategy)
          : value.dedupingStrategy,
      destination_bucket_name: value.destinationBucketName,
      error_message: value.errorMessage,
      file_name: value.fileName,
      file_path: value.filePath,
      file_size: value.fileSize,
      file_type: ArchiveFileTypeSerializer.serialize(value.fileType),
      harbor_id: value.harborId,
      id: value.id,
      operation_type: ArchiveOperationTypeSerializer.serialize(value.operationType),
      organization_id: value.organizationId,
      prefix: value.prefix,
      status: ArchiveOperationStatusSerializer.serialize(value.status),
      strip_prefix: value.stripPrefix,
      updated_at: value.updatedAt,
    };
  },
};
