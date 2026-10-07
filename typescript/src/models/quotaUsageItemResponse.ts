// this file is @generated
import { extraProperties } from "../json.js";
import {
  type QuotaResourceType,
  QuotaResourceTypeSerializer,
} from "./quotaResourceType.js";
import { type QuotaStatus, QuotaStatusSerializer } from "./quotaStatus.js";

export interface QuotaUsageItemResponse {
  current: number;
  limit: number;
  /** Usage percentage (0-100+), -1 if unlimited */
  percentage: number;
  resourceType: QuotaResourceType;
  status: QuotaStatus;
}

/** Converts `QuotaUsageItemResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaUsageItemResponseSerializer = {
  parse(json: any): QuotaUsageItemResponse {
    return {
      ...extraProperties(json, [
        "current",
        "limit",
        "percentage",
        "resource_type",
        "status",
      ]),
      current: json["current"],
      limit: json["limit"],
      percentage: json["percentage"],
      resourceType: QuotaResourceTypeSerializer.parse(json["resource_type"]),
      status: QuotaStatusSerializer.parse(json["status"]),
    };
  },

  serialize(value: QuotaUsageItemResponse): any {
    return {
      ...extraProperties(value, [
        "current",
        "limit",
        "percentage",
        "resourceType",
        "status",
      ]),
      current: value.current,
      limit: value.limit,
      percentage: value.percentage,
      resource_type: QuotaResourceTypeSerializer.serialize(value.resourceType),
      status: QuotaStatusSerializer.serialize(value.status),
    };
  },
};
