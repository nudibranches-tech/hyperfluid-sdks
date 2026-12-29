// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * Audit payload of a bucket creation: who created it, where, and with what.
 * Tag keys are recorded, never their values.
 */
export interface BucketCreatedLog {
  /** `user:<user id>` or `sa:<client id>`. */
  actor: string;
  bucket: string;
  harbor: string;
  lifecycleRuleIds?: string[] | undefined;
  objectLock: boolean;
  /** `GOVERNANCE` or `COMPLIANCE`, when a default retention was set. */
  objectLockMode?: string | null | undefined;
  objectLockRetentionDays?: number | null | undefined;
  objectLockRetentionYears?: number | null | undefined;
  /** `console` (the console and its API) or `s3` (the S3 endpoint). */
  origin: string;
  quotaGb?: number | null | undefined;
  /**
   * What every grant on the bucket names: `<environment slug>/<object
   * name>`; named `resource_id` so the audit-log API's filter reaches it.
   */
  resourceId: string;
  sensitivity?: string | null | undefined;
  tagKeys?: string[] | undefined;
  versioningEnabled: boolean;
  zoneId: string;
}

/** Converts `BucketCreatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketCreatedLogSerializer = {
  parse(json: any, path = "$"): BucketCreatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "bucket",
        "harbor",
        "lifecycle_rule_ids",
        "object_lock",
        "object_lock_mode",
        "object_lock_retention_days",
        "object_lock_retention_years",
        "origin",
        "quota_gb",
        "resource_id",
        "sensitivity",
        "tag_keys",
        "versioning_enabled",
        "zone_id",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      bucket: decodeString(json["bucket"], path, "bucket"),
      harbor: decodeString(json["harbor"], path, "harbor"),
      lifecycleRuleIds:
        json["lifecycle_rule_ids"] != null
          ? decodeList(
              json["lifecycle_rule_ids"],
              path,
              "lifecycle_rule_ids",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      objectLock: decodeBoolean(json["object_lock"], path, "object_lock"),
      objectLockMode:
        json["object_lock_mode"] != null
          ? decodeString(json["object_lock_mode"], path, "object_lock_mode")
          : json["object_lock_mode"],
      objectLockRetentionDays:
        json["object_lock_retention_days"] != null
          ? decodeInteger(
              json["object_lock_retention_days"],
              path,
              "object_lock_retention_days"
            )
          : json["object_lock_retention_days"],
      objectLockRetentionYears:
        json["object_lock_retention_years"] != null
          ? decodeInteger(
              json["object_lock_retention_years"],
              path,
              "object_lock_retention_years"
            )
          : json["object_lock_retention_years"],
      origin: decodeString(json["origin"], path, "origin"),
      quotaGb:
        json["quota_gb"] != null
          ? decodeInteger(json["quota_gb"], path, "quota_gb")
          : json["quota_gb"],
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      sensitivity:
        json["sensitivity"] != null
          ? decodeString(json["sensitivity"], path, "sensitivity")
          : json["sensitivity"],
      tagKeys:
        json["tag_keys"] != null
          ? decodeList(
              json["tag_keys"],
              path,
              "tag_keys",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      versioningEnabled: decodeBoolean(
        json["versioning_enabled"],
        path,
        "versioning_enabled"
      ),
      zoneId: decodeString(json["zone_id"], path, "zone_id"),
    };
  },

  serialize(value: BucketCreatedLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "bucket",
        "harbor",
        "lifecycleRuleIds",
        "objectLock",
        "objectLockMode",
        "objectLockRetentionDays",
        "objectLockRetentionYears",
        "origin",
        "quotaGb",
        "resourceId",
        "sensitivity",
        "tagKeys",
        "versioningEnabled",
        "zoneId",
      ]),
      actor: value.actor,
      bucket: value.bucket,
      harbor: value.harbor,
      lifecycle_rule_ids: value.lifecycleRuleIds,
      object_lock: value.objectLock,
      object_lock_mode: value.objectLockMode,
      object_lock_retention_days: value.objectLockRetentionDays,
      object_lock_retention_years: value.objectLockRetentionYears,
      origin: value.origin,
      quota_gb: value.quotaGb,
      resource_id: value.resourceId,
      sensitivity: value.sensitivity,
      tag_keys: value.tagKeys,
      versioning_enabled: value.versioningEnabled,
      zone_id: value.zoneId,
    };
  },
};
