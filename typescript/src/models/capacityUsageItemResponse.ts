// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type QuotaCapacityDimension,
  QuotaCapacityDimensionSerializer,
} from "./quotaCapacityDimension.js";
import { type QuotaStatus, QuotaStatusSerializer } from "./quotaStatus.js";

export interface CapacityUsageItemResponse {
  current: number;
  dimension: QuotaCapacityDimension | (string & {});
  limit: number;
  /**
   * Usage percentage (0-100+) based on post-admission value (current + requested),
   * or -1 if unlimited (limit < 0).
   */
  percentage: number;
  requested: number;
  status: QuotaStatus | (string & {});
  /** Canonical display unit for the dimension's values (millicores / MiB / GiB). */
  unit: string;
}

/** Converts `CapacityUsageItemResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CapacityUsageItemResponseSerializer = {
  parse(json: any, path = "$"): CapacityUsageItemResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "current",
        "dimension",
        "limit",
        "percentage",
        "requested",
        "status",
        "unit",
      ]),
      current: decodeInteger(json["current"], path, "current"),
      dimension: QuotaCapacityDimensionSerializer.parse(
        json["dimension"],
        decodePath(path, "dimension")
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      percentage: decodeNumber(json["percentage"], path, "percentage"),
      requested: decodeInteger(json["requested"], path, "requested"),
      status: QuotaStatusSerializer.parse(json["status"], decodePath(path, "status")),
      unit: decodeString(json["unit"], path, "unit"),
    };
  },

  serialize(value: CapacityUsageItemResponse): any {
    return {
      ...extraProperties(value, [
        "current",
        "dimension",
        "limit",
        "percentage",
        "requested",
        "status",
        "unit",
      ]),
      current: value.current,
      dimension: QuotaCapacityDimensionSerializer.serialize(value.dimension),
      limit: value.limit,
      percentage: value.percentage,
      requested: value.requested,
      status: QuotaStatusSerializer.serialize(value.status),
      unit: value.unit,
    };
  },
};
