// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject, decodePath } from "../decode.js";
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
  resourceType: QuotaResourceType | (string & {});
  status: QuotaStatus | (string & {});
}

/** Converts `QuotaUsageItemResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaUsageItemResponseSerializer = {
  parse(json: any, path = "$"): QuotaUsageItemResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "current",
        "limit",
        "percentage",
        "resource_type",
        "status",
      ]),
      current: decodeInteger(json["current"], path, "current"),
      limit: decodeInteger(json["limit"], path, "limit"),
      percentage: decodeNumber(json["percentage"], path, "percentage"),
      resourceType: QuotaResourceTypeSerializer.parse(
        json["resource_type"],
        decodePath(path, "resource_type")
      ),
      status: QuotaStatusSerializer.parse(json["status"], decodePath(path, "status")),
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
