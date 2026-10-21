// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface PatchHfBucketRequest {
  /** Toggle write freeze. Reads stay unaffected. */
  freezeWrites?: boolean | null | undefined;
  /** New per-bucket quota in GB. `Some(0)` clears the quota (admins only). */
  quotaGb?: number | null | undefined;
  /**
   * Raise or lower the data classification (ADR-0048 D3, decision 13).
   * Raising to `High` is refused when the bucket's zone resolves to a
   * backend whose perimeter is `Outside` the customer's certified
   * perimeter.
   */
  sensitivity?: string | null | undefined;
}

/** Converts `PatchHfBucketRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchHfBucketRequestSerializer = {
  parse(json: any, path = "$"): PatchHfBucketRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["freeze_writes", "quota_gb", "sensitivity"]),
      freezeWrites:
        json["freeze_writes"] != null
          ? decodeBoolean(json["freeze_writes"], path, "freeze_writes")
          : json["freeze_writes"],
      quotaGb:
        json["quota_gb"] != null
          ? decodeInteger(json["quota_gb"], path, "quota_gb")
          : json["quota_gb"],
      sensitivity:
        json["sensitivity"] != null
          ? decodeString(json["sensitivity"], path, "sensitivity")
          : json["sensitivity"],
    };
  },

  serialize(value: PatchHfBucketRequest): any {
    return {
      ...extraProperties(value, ["freezeWrites", "quotaGb", "sensitivity"]),
      freeze_writes: value.freezeWrites,
      quota_gb: value.quotaGb,
      sensitivity: value.sensitivity,
    };
  },
};
