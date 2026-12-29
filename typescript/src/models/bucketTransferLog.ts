// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type BucketTransferResult,
  BucketTransferResultSerializer,
} from "./bucketTransferResult.js";
/** A copy or a move of selected objects. It counts them, and never lists their keys. */
export interface BucketTransferLog {
  /**
   * The principal behind the operation as `<kind>:<console id>`, as
   * `ArchiveTransferLog.actor`.
   */
  actor: string;
  /** The bucket the objects are read from. */
  bucketName: string;
  destinationBucketName: string;
  /** The folder they are written under; `""` for the root of the bucket. */
  destinationPrefix: string;
  /** The objects and folders the principal selected. */
  entryCount: number;
  /** Why it failed, or what a completed one left undone. */
  errorCode?: string | null | undefined;
  harborId: string;
  /** The counts below are set once the operation ended. */
  objectsCopied?: number | null | undefined;
  objectsSkipped?: number | null | undefined;
  /**
   * The objects a copy or a move wrote without the storage confirming it. Their
   * originals were kept, and they count in none of the above.
   */
  objectsUnconfirmed?: number | null | undefined;
  /** `fail`, `skip` or `overwrite`. */
  onConflict: string;
  operationId: string;
  organizationId: string;
  result: BucketTransferResult | (string & {});
  sourcesDeleted?: number | null | undefined;
  sourcesKept?: number | null | undefined;
}

/** Converts `BucketTransferLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketTransferLogSerializer = {
  parse(json: any, path = "$"): BucketTransferLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "bucket_name",
        "destination_bucket_name",
        "destination_prefix",
        "entry_count",
        "error_code",
        "harbor_id",
        "objects_copied",
        "objects_skipped",
        "objects_unconfirmed",
        "on_conflict",
        "operation_id",
        "organization_id",
        "result",
        "sources_deleted",
        "sources_kept",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      destinationBucketName: decodeString(
        json["destination_bucket_name"],
        path,
        "destination_bucket_name"
      ),
      destinationPrefix: decodeString(
        json["destination_prefix"],
        path,
        "destination_prefix"
      ),
      entryCount: decodeInteger(json["entry_count"], path, "entry_count"),
      errorCode:
        json["error_code"] != null
          ? decodeString(json["error_code"], path, "error_code")
          : json["error_code"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      objectsCopied:
        json["objects_copied"] != null
          ? decodeInteger(json["objects_copied"], path, "objects_copied")
          : json["objects_copied"],
      objectsSkipped:
        json["objects_skipped"] != null
          ? decodeInteger(json["objects_skipped"], path, "objects_skipped")
          : json["objects_skipped"],
      objectsUnconfirmed:
        json["objects_unconfirmed"] != null
          ? decodeInteger(json["objects_unconfirmed"], path, "objects_unconfirmed")
          : json["objects_unconfirmed"],
      onConflict: decodeString(json["on_conflict"], path, "on_conflict"),
      operationId: decodeString(json["operation_id"], path, "operation_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      result: BucketTransferResultSerializer.parse(
        json["result"],
        decodePath(path, "result")
      ),
      sourcesDeleted:
        json["sources_deleted"] != null
          ? decodeInteger(json["sources_deleted"], path, "sources_deleted")
          : json["sources_deleted"],
      sourcesKept:
        json["sources_kept"] != null
          ? decodeInteger(json["sources_kept"], path, "sources_kept")
          : json["sources_kept"],
    };
  },

  serialize(value: BucketTransferLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "bucketName",
        "destinationBucketName",
        "destinationPrefix",
        "entryCount",
        "errorCode",
        "harborId",
        "objectsCopied",
        "objectsSkipped",
        "objectsUnconfirmed",
        "onConflict",
        "operationId",
        "organizationId",
        "result",
        "sourcesDeleted",
        "sourcesKept",
      ]),
      actor: value.actor,
      bucket_name: value.bucketName,
      destination_bucket_name: value.destinationBucketName,
      destination_prefix: value.destinationPrefix,
      entry_count: value.entryCount,
      error_code: value.errorCode,
      harbor_id: value.harborId,
      objects_copied: value.objectsCopied,
      objects_skipped: value.objectsSkipped,
      objects_unconfirmed: value.objectsUnconfirmed,
      on_conflict: value.onConflict,
      operation_id: value.operationId,
      organization_id: value.organizationId,
      result: BucketTransferResultSerializer.serialize(value.result),
      sources_deleted: value.sourcesDeleted,
      sources_kept: value.sourcesKept,
    };
  },
};
