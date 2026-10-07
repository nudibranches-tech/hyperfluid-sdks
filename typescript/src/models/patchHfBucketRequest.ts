// this file is @generated
import { extraProperties } from "../json.js";

export interface PatchHfBucketRequest {
  /** Toggle write freeze. Reads stay unaffected. */
  freezeWrites?: boolean | null | undefined;
  /** New per-bucket quota in GB. `Some(0)` clears the quota (admins only). */
  quotaGb?: number | null | undefined;
}

/** Converts `PatchHfBucketRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchHfBucketRequestSerializer = {
  parse(json: any): PatchHfBucketRequest {
    return {
      ...extraProperties(json, ["freeze_writes", "quota_gb"]),
      freezeWrites: json["freeze_writes"],
      quotaGb: json["quota_gb"],
    };
  },

  serialize(value: PatchHfBucketRequest): any {
    return {
      ...extraProperties(value, ["freezeWrites", "quotaGb"]),
      freeze_writes: value.freezeWrites,
      quota_gb: value.quotaGb,
    };
  },
};
