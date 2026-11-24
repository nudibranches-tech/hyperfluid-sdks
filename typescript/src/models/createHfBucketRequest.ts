// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BucketTagInput, BucketTagInputSerializer } from "./bucketTagInput.js";
import {
  type LifecycleRuleInput,
  LifecycleRuleInputSerializer,
} from "./lifecycleRuleInput.js";
import { type ObjectLockInput, ObjectLockInputSerializer } from "./objectLockInput.js";

export interface CreateHfBucketRequest {
  /**
   * Lifecycle rules. Omitted or empty writes nothing. Needs
   * `bucket:update`, plus `bucket:protection_update` for a rule that
   * deletes previous versions or expires anything on a locked bucket.
   */
  lifecycle?: LifecycleRuleInput[] | null | undefined;
  /**
   * On an `s3`-driver zone this is the suffix only: the console prepends
   * the organization's prefix (ADR-0048 D6) before anything is created.
   */
  name: string;
  objectLock?: ObjectLockInput | null | undefined;
  /**
   * Per-bucket quota in GB, at least 1. Omit it to take the organization's
   * default per-bucket quota on the zone. A quota above the ceiling of the
   * organization's grant on the zone's backend is refused (403), never
   * lowered (ADR-0048 D4).
   */
  quotaGb?: number | null | undefined;
  /**
   * Data classification (ADR-0048 D3, decision 13). `High` is refused when
   * the zone's resolved backend perimeter is `Outside` the customer's
   * certified perimeter. `None` means "unset / low default".
   */
  sensitivity?: string | null | undefined;
  /** Bucket tags. Omitted or empty writes nothing. Needs `bucket:update`. */
  tags?: BucketTagInput[] | null | undefined;
  /**
   * `true` turns object versioning on from the first write; omitted or
   * `false` writes nothing. Needs `bucket:protection_update` on the
   * bucket. Versioning cannot be removed later, only suspended.
   */
  versioning?: boolean | null | undefined;
  /**
   * Storage zone the bucket lands in; omit for the primary. A non-default
   * value must be a zone the org has enabled.
   */
  zoneId?: string | null | undefined;
}

/** Converts `CreateHfBucketRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateHfBucketRequestSerializer = {
  parse(json: any, path = "$"): CreateHfBucketRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "lifecycle",
        "name",
        "object_lock",
        "quota_gb",
        "sensitivity",
        "tags",
        "versioning",
        "zone_id",
      ]),
      lifecycle:
        json["lifecycle"] != null
          ? decodeList(
              json["lifecycle"],
              path,
              "lifecycle",
              (item: any, p: string, i: number) =>
                LifecycleRuleInputSerializer.parse(item, decodePath(p, i))
            )
          : json["lifecycle"],
      name: decodeString(json["name"], path, "name"),
      objectLock:
        json["object_lock"] != null
          ? ObjectLockInputSerializer.parse(
              json["object_lock"],
              decodePath(path, "object_lock")
            )
          : json["object_lock"],
      quotaGb:
        json["quota_gb"] != null
          ? decodeInteger(json["quota_gb"], path, "quota_gb")
          : json["quota_gb"],
      sensitivity:
        json["sensitivity"] != null
          ? decodeString(json["sensitivity"], path, "sensitivity")
          : json["sensitivity"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              BucketTagInputSerializer.parse(item, decodePath(p, i))
            )
          : json["tags"],
      versioning:
        json["versioning"] != null
          ? decodeBoolean(json["versioning"], path, "versioning")
          : json["versioning"],
      zoneId:
        json["zone_id"] != null
          ? decodeString(json["zone_id"], path, "zone_id")
          : json["zone_id"],
    };
  },

  serialize(value: CreateHfBucketRequest): any {
    return {
      ...extraProperties(value, [
        "lifecycle",
        "name",
        "objectLock",
        "quotaGb",
        "sensitivity",
        "tags",
        "versioning",
        "zoneId",
      ]),
      lifecycle:
        value.lifecycle != null
          ? value.lifecycle.map((item: any) =>
              LifecycleRuleInputSerializer.serialize(item)
            )
          : value.lifecycle,
      name: value.name,
      object_lock:
        value.objectLock != null
          ? ObjectLockInputSerializer.serialize(value.objectLock)
          : value.objectLock,
      quota_gb: value.quotaGb,
      sensitivity: value.sensitivity,
      tags:
        value.tags != null
          ? value.tags.map((item: any) => BucketTagInputSerializer.serialize(item))
          : value.tags,
      versioning: value.versioning,
      zone_id: value.zoneId,
    };
  },
};
