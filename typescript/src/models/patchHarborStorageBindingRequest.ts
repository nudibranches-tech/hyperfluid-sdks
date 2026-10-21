// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface PatchHarborStorageBindingRequest {
  /**
   * New per-tenant storage quota in GB. Enforced by RGW on the tenant
   * owner. Omit to leave the quota unchanged.
   */
  quotaGb?: number | null | undefined;
}

/** Converts `PatchHarborStorageBindingRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchHarborStorageBindingRequestSerializer = {
  parse(json: any, path = "$"): PatchHarborStorageBindingRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["quota_gb"]),
      quotaGb:
        json["quota_gb"] != null
          ? decodeInteger(json["quota_gb"], path, "quota_gb")
          : json["quota_gb"],
    };
  },

  serialize(value: PatchHarborStorageBindingRequest): any {
    return {
      ...extraProperties(value, ["quotaGb"]),
      quota_gb: value.quotaGb,
    };
  },
};
