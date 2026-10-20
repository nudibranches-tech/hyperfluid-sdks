// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): OrganizationQuotaResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["capacity", "profile", "usage"]),
      capacity: decodeList(
        json["capacity"],
        path,
        "capacity",
        (item: any, p: string, i: number) =>
          CapacityUsageItemResponseSerializer.parse(item, decodePath(p, i))
      ),
      profile: QuotaProfileResponseSerializer.parse(
        json["profile"],
        decodePath(path, "profile")
      ),
      usage: decodeList(json["usage"], path, "usage", (item: any, p: string, i: number) =>
        QuotaUsageItemResponseSerializer.parse(item, decodePath(p, i))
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
