// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ArchiveFileType, ArchiveFileTypeSerializer } from "./archiveFileType.js";
import {
  type ArchiveOperationStatus,
  ArchiveOperationStatusSerializer,
} from "./archiveOperationStatus.js";
import {
  type ArchiveOperationType,
  ArchiveOperationTypeSerializer,
} from "./archiveOperationType.js";
import { type ArchiveSelection, ArchiveSelectionSerializer } from "./archiveSelection.js";
import { type BucketTransfer, BucketTransferSerializer } from "./bucketTransfer.js";
import { type DedupingStrategy, DedupingStrategySerializer } from "./dedupingStrategy.js";

export interface BucketArchiveOperation {
  /** The bucket the operation acts on: export source / import target. */
  bucketName: string;
  /** The source bytes the running attempt has read. */
  bytesDone: number;
  /** The source bytes the running attempt will read, once its listing is done. */
  bytesTotal?: number | null | undefined;
  completedAt?: Date | null | undefined;
  createdAt: Date;
  dedupingStrategy?: DedupingStrategy | null | undefined;
  /**
   * The staging bucket holding the archive object: export destination / import source.
   * For a copy or a move, the bucket the objects are written into.
   */
  destinationBucketName: string;
  /** Whether the archive object lives in the environment's transit bucket. */
  destinationIsTransit: boolean;
  /**
   * Stable machine-readable failure code, for clients to translate. On a
   * `completed` export it is a warning about the archive, which can be
   * downloaded: files were deleted meanwhile and are not in it, or it is
   * too large to be imported back. On a `completed` move, originals were
   * not deleted; on a `completed` copy or move, selected objects were
   * deleted before they were copied.
   */
  errorCode?: string | null | undefined;
  errorMessage?: string | null | undefined;
  /** When a transit export's download window closes. */
  expiresAt?: Date | null | undefined;
  /**
   * The name of the archive file; `copy` or `move` for a copy or a move,
   * which has none
   */
  fileName: string;
  /** The path of the archive file */
  filePath?: string | null | undefined;
  /** The size of the archive file */
  fileSize?: number | null | undefined;
  fileType: ArchiveFileType | (string & {});
  /** The Harbor owning both the operated bucket and the staging bucket. */
  harborId: string;
  id: string;
  /** The objects the running attempt has written. */
  objectsDone: number;
  /** The objects the running attempt will write, once its listing is done. */
  objectsTotal?: number | null | undefined;
  operationType: ArchiveOperationType | (string & {});
  organizationId: string;
  /**
   * If the operation is an import, the prefix to add to all files when extracting the archive
   * If the operation is an export, the prefix to filter which files to include in the export (only files matching this prefix will be exported)
   */
  prefix?: string | null | undefined;
  selection?: ArchiveSelection | null | undefined;
  status: ArchiveOperationStatus | (string & {});
  /** Whether to strip the prefix from file paths when creating the archive (export only) */
  stripPrefix: boolean;
  transfer?: BucketTransfer | null | undefined;
  updatedAt: Date;
}

/** Converts `BucketArchiveOperation` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketArchiveOperationSerializer = {
  parse(json: any, path = "$"): BucketArchiveOperation {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "bytes_done",
        "bytes_total",
        "completed_at",
        "created_at",
        "deduping_strategy",
        "destination_bucket_name",
        "destination_is_transit",
        "error_code",
        "error_message",
        "expires_at",
        "file_name",
        "file_path",
        "file_size",
        "file_type",
        "harbor_id",
        "id",
        "objects_done",
        "objects_total",
        "operation_type",
        "organization_id",
        "prefix",
        "selection",
        "status",
        "strip_prefix",
        "transfer",
        "updated_at",
      ]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      bytesDone: decodeInteger(json["bytes_done"], path, "bytes_done"),
      bytesTotal:
        json["bytes_total"] != null
          ? decodeInteger(json["bytes_total"], path, "bytes_total")
          : json["bytes_total"],
      completedAt:
        json["completed_at"] != null
          ? decodeDateTime(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dedupingStrategy:
        json["deduping_strategy"] != null
          ? DedupingStrategySerializer.parse(
              json["deduping_strategy"],
              decodePath(path, "deduping_strategy")
            )
          : json["deduping_strategy"],
      destinationBucketName: decodeString(
        json["destination_bucket_name"],
        path,
        "destination_bucket_name"
      ),
      destinationIsTransit: decodeBoolean(
        json["destination_is_transit"],
        path,
        "destination_is_transit"
      ),
      errorCode:
        json["error_code"] != null
          ? decodeString(json["error_code"], path, "error_code")
          : json["error_code"],
      errorMessage:
        json["error_message"] != null
          ? decodeString(json["error_message"], path, "error_message")
          : json["error_message"],
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      fileName: decodeString(json["file_name"], path, "file_name"),
      filePath:
        json["file_path"] != null
          ? decodeString(json["file_path"], path, "file_path")
          : json["file_path"],
      fileSize:
        json["file_size"] != null
          ? decodeInteger(json["file_size"], path, "file_size")
          : json["file_size"],
      fileType: ArchiveFileTypeSerializer.parse(
        json["file_type"],
        decodePath(path, "file_type")
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      objectsDone: decodeInteger(json["objects_done"], path, "objects_done"),
      objectsTotal:
        json["objects_total"] != null
          ? decodeInteger(json["objects_total"], path, "objects_total")
          : json["objects_total"],
      operationType: ArchiveOperationTypeSerializer.parse(
        json["operation_type"],
        decodePath(path, "operation_type")
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      prefix:
        json["prefix"] != null
          ? decodeString(json["prefix"], path, "prefix")
          : json["prefix"],
      selection:
        json["selection"] != null
          ? ArchiveSelectionSerializer.parse(
              json["selection"],
              decodePath(path, "selection")
            )
          : json["selection"],
      status: ArchiveOperationStatusSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      stripPrefix: decodeBoolean(json["strip_prefix"], path, "strip_prefix"),
      transfer:
        json["transfer"] != null
          ? BucketTransferSerializer.parse(json["transfer"], decodePath(path, "transfer"))
          : json["transfer"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: BucketArchiveOperation): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "bytesDone",
        "bytesTotal",
        "completedAt",
        "createdAt",
        "dedupingStrategy",
        "destinationBucketName",
        "destinationIsTransit",
        "errorCode",
        "errorMessage",
        "expiresAt",
        "fileName",
        "filePath",
        "fileSize",
        "fileType",
        "harborId",
        "id",
        "objectsDone",
        "objectsTotal",
        "operationType",
        "organizationId",
        "prefix",
        "selection",
        "status",
        "stripPrefix",
        "transfer",
        "updatedAt",
      ]),
      bucket_name: value.bucketName,
      bytes_done: value.bytesDone,
      bytes_total: value.bytesTotal,
      completed_at: value.completedAt,
      created_at: value.createdAt,
      deduping_strategy:
        value.dedupingStrategy != null
          ? DedupingStrategySerializer.serialize(value.dedupingStrategy)
          : value.dedupingStrategy,
      destination_bucket_name: value.destinationBucketName,
      destination_is_transit: value.destinationIsTransit,
      error_code: value.errorCode,
      error_message: value.errorMessage,
      expires_at: value.expiresAt,
      file_name: value.fileName,
      file_path: value.filePath,
      file_size: value.fileSize,
      file_type: ArchiveFileTypeSerializer.serialize(value.fileType),
      harbor_id: value.harborId,
      id: value.id,
      objects_done: value.objectsDone,
      objects_total: value.objectsTotal,
      operation_type: ArchiveOperationTypeSerializer.serialize(value.operationType),
      organization_id: value.organizationId,
      prefix: value.prefix,
      selection:
        value.selection != null
          ? ArchiveSelectionSerializer.serialize(value.selection)
          : value.selection,
      status: ArchiveOperationStatusSerializer.serialize(value.status),
      strip_prefix: value.stripPrefix,
      transfer:
        value.transfer != null
          ? BucketTransferSerializer.serialize(value.transfer)
          : value.transfer,
      updated_at: value.updatedAt,
    };
  },
};
