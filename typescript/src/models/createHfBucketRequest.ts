// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface CreateHfBucketRequest {
  /**
   * On an `s3`-driver zone this is the suffix only: the console prepends
   * the organization's prefix (ADR-0048 D6) before anything is created.
   */
  name: string;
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
      ...extraProperties(json, ["name", "quota_gb", "sensitivity", "zone_id"]),
      name: decodeString(json["name"], path, "name"),
      quotaGb:
        json["quota_gb"] != null
          ? decodeInteger(json["quota_gb"], path, "quota_gb")
          : json["quota_gb"],
      sensitivity:
        json["sensitivity"] != null
          ? decodeString(json["sensitivity"], path, "sensitivity")
          : json["sensitivity"],
      zoneId:
        json["zone_id"] != null
          ? decodeString(json["zone_id"], path, "zone_id")
          : json["zone_id"],
    };
  },

  serialize(value: CreateHfBucketRequest): any {
    return {
      ...extraProperties(value, ["name", "quotaGb", "sensitivity", "zoneId"]),
      name: value.name,
      quota_gb: value.quotaGb,
      sensitivity: value.sensitivity,
      zone_id: value.zoneId,
    };
  },
};
