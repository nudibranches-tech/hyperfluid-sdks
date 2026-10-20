// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for one usage sweep over one organization's buckets on one
 * backend. It names who read (the collector's principal), where (the
 * backend and its driver), how much (buckets read, and those whose read
 * failed) and when; never a bucket's content, key or credential.
 */
export interface ObjectStorageUsageCollectedLog {
  /** The `ObjectStorageBackend` (the zone id) the buckets live on. */
  backend: string;
  /** Buckets whose read failed (nothing recorded for them this sweep). */
  bucketsFailed: number;
  /** Buckets whose usage was read and recorded. */
  bucketsRead: number;
  /** `cephRgw` or `s3`. */
  driver: string;
  finishedAt: Date;
  /** Always [`OBJECT_STORAGE_USAGE_COLLECTOR_PRINCIPAL`]. */
  principal: string;
  startedAt: Date;
}

/** Converts `ObjectStorageUsageCollectedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectStorageUsageCollectedLogSerializer = {
  parse(json: any, path = "$"): ObjectStorageUsageCollectedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backend",
        "buckets_failed",
        "buckets_read",
        "driver",
        "finished_at",
        "principal",
        "started_at",
      ]),
      backend: decodeString(json["backend"], path, "backend"),
      bucketsFailed: decodeInteger(json["buckets_failed"], path, "buckets_failed"),
      bucketsRead: decodeInteger(json["buckets_read"], path, "buckets_read"),
      driver: decodeString(json["driver"], path, "driver"),
      finishedAt: decodeDateTime(json["finished_at"], path, "finished_at"),
      principal: decodeString(json["principal"], path, "principal"),
      startedAt: decodeDateTime(json["started_at"], path, "started_at"),
    };
  },

  serialize(value: ObjectStorageUsageCollectedLog): any {
    return {
      ...extraProperties(value, [
        "backend",
        "bucketsFailed",
        "bucketsRead",
        "driver",
        "finishedAt",
        "principal",
        "startedAt",
      ]),
      backend: value.backend,
      buckets_failed: value.bucketsFailed,
      buckets_read: value.bucketsRead,
      driver: value.driver,
      finished_at: value.finishedAt,
      principal: value.principal,
      started_at: value.startedAt,
    };
  },
};
