// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";

export interface PatchOrgStorageRequest {
  /** New default per-bucket quota in GB. Applied to *new* buckets. */
  defaultPerBucketQuotaGb?: number | null | undefined;
  /**
   * Org-wide kill switch. `true` denies all mutating S3 ops across the org
   * until flipped back. Reads stay unaffected.
   */
  freezeWrites?: boolean | null | undefined;
  /** Object storage gateway replicas. */
  rgwInstances?: number | null | undefined;
  /** Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit. */
  storageQuotaGb?: number | null | undefined;
}

/** Converts `PatchOrgStorageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchOrgStorageRequestSerializer = {
  parse(json: any, path = "$"): PatchOrgStorageRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "default_per_bucket_quota_gb",
        "freeze_writes",
        "rgw_instances",
        "storage_quota_gb",
      ]),
      defaultPerBucketQuotaGb:
        json["default_per_bucket_quota_gb"] != null
          ? decodeInteger(
              json["default_per_bucket_quota_gb"],
              path,
              "default_per_bucket_quota_gb"
            )
          : json["default_per_bucket_quota_gb"],
      freezeWrites:
        json["freeze_writes"] != null
          ? decodeBoolean(json["freeze_writes"], path, "freeze_writes")
          : json["freeze_writes"],
      rgwInstances:
        json["rgw_instances"] != null
          ? decodeInteger(json["rgw_instances"], path, "rgw_instances")
          : json["rgw_instances"],
      storageQuotaGb:
        json["storage_quota_gb"] != null
          ? decodeInteger(json["storage_quota_gb"], path, "storage_quota_gb")
          : json["storage_quota_gb"],
    };
  },

  serialize(value: PatchOrgStorageRequest): any {
    return {
      ...extraProperties(value, [
        "defaultPerBucketQuotaGb",
        "freezeWrites",
        "rgwInstances",
        "storageQuotaGb",
      ]),
      default_per_bucket_quota_gb: value.defaultPerBucketQuotaGb,
      freeze_writes: value.freezeWrites,
      rgw_instances: value.rgwInstances,
      storage_quota_gb: value.storageQuotaGb,
    };
  },
};
