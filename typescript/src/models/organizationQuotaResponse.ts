// this file is @generated
import { extraProperties } from "../json.js";
import {
  type CapacityUsageItemResponse,
  CapacityUsageItemResponseSerializer,
} from "./capacityUsageItemResponse.js";
import {
  type QuotaProfileResponse,
  QuotaProfileResponseSerializer,
} from "./quotaProfileResponse.js";
import {
  type QuotaUsageItemResponse,
  QuotaUsageItemResponseSerializer,
} from "./quotaUsageItemResponse.js";

export interface OrganizationQuotaResponse {
  capacity: CapacityUsageItemResponse[];
  profile: QuotaProfileResponse;
  usage: QuotaUsageItemResponse[];
}

/** Converts `OrganizationQuotaResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationQuotaResponseSerializer = {
  parse(json: any): OrganizationQuotaResponse {
    return {
      ...extraProperties(json, ["capacity", "profile", "usage"]),
      capacity: json["capacity"].map((item: any) =>
        CapacityUsageItemResponseSerializer.parse(item)
      ),
      profile: QuotaProfileResponseSerializer.parse(json["profile"]),
      usage: json["usage"].map((item: any) =>
        QuotaUsageItemResponseSerializer.parse(item)
      ),
    };
  },

  serialize(value: OrganizationQuotaResponse): any {
    return {
      ...extraProperties(value, ["capacity", "profile", "usage"]),
      capacity: value.capacity.map((item: any) =>
        CapacityUsageItemResponseSerializer.serialize(item)
      ),
      profile: QuotaProfileResponseSerializer.serialize(value.profile),
      usage: value.usage.map((item: any) =>
        QuotaUsageItemResponseSerializer.serialize(item)
      ),
    };
  },
};
