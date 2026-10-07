// this file is @generated
import { extraProperties } from "../json.js";

export interface PatchHarborStorageBindingRequest {
  /**
   * New per-tenant storage quota in GB. Enforced by RGW on the tenant
   * owner. Omit to leave the quota unchanged.
   */
  quotaGb?: number | null | undefined;
}

/** Converts `PatchHarborStorageBindingRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchHarborStorageBindingRequestSerializer = {
  parse(json: any): PatchHarborStorageBindingRequest {
    return {
      ...extraProperties(json, ["quota_gb"]),
      quotaGb: json["quota_gb"],
    };
  },

  serialize(value: PatchHarborStorageBindingRequest): any {
    return {
      ...extraProperties(value, ["quotaGb"]),
      quota_gb: value.quotaGb,
    };
  },
};
