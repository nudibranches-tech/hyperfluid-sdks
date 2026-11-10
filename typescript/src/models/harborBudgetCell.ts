// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type QuotaStatus, QuotaStatusSerializer } from "./quotaStatus.js";
import {
  type StorageLimitScope,
  StorageLimitScopeSerializer,
} from "./storageLimitScope.js";
import { type VolumeProduct, VolumeProductSerializer } from "./volumeProduct.js";
/** One harbor budget cell, with the organization's limit at the same level. */
export interface HarborBudgetCell {
  backend?: string | null | undefined;
  /** The budget, GiB, `-1` = unlimited. */
  budget: number;
  /**
   * The organization's limit is the tighter one, so it clips the budget
   * (an org limit lowered below a budget never rewrites the budget).
   */
  clipped: boolean;
  /**
   * `min(budget, organization limit)`: what actually bounds the harbor at
   * this level. `-1` = unlimited.
   */
  effective: number;
  /** `total_gb`, `by_backend.<backend>` or `by_product.<Product>`. */
  key: string;
  /**
   * The organization's effective limit at the same level, when it has one
   * (`-1` = unlimited). `total_gb` has none: it counts Kafka, which
   * `max_storage_gb` does not, so the two are not compared.
   */
  organizationLimit?: number | null | undefined;
  overLimit: boolean;
  product?: (VolumeProduct | (string & {})) | null | undefined;
  scope: StorageLimitScope | (string & {});
  status: QuotaStatus | (string & {});
  /** GiB the harbor holds at this level. */
  usage: number;
}

/** Converts `HarborBudgetCell` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborBudgetCellSerializer = {
  parse(json: any, path = "$"): HarborBudgetCell {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backend",
        "budget",
        "clipped",
        "effective",
        "key",
        "organization_limit",
        "over_limit",
        "product",
        "scope",
        "status",
        "usage",
      ]),
      backend:
        json["backend"] != null
          ? decodeString(json["backend"], path, "backend")
          : json["backend"],
      budget: decodeInteger(json["budget"], path, "budget"),
      clipped: decodeBoolean(json["clipped"], path, "clipped"),
      effective: decodeInteger(json["effective"], path, "effective"),
      key: decodeString(json["key"], path, "key"),
      organizationLimit:
        json["organization_limit"] != null
          ? decodeInteger(json["organization_limit"], path, "organization_limit")
          : json["organization_limit"],
      overLimit: decodeBoolean(json["over_limit"], path, "over_limit"),
      product:
        json["product"] != null
          ? VolumeProductSerializer.parse(json["product"], decodePath(path, "product"))
          : json["product"],
      scope: StorageLimitScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
      status: QuotaStatusSerializer.parse(json["status"], decodePath(path, "status")),
      usage: decodeInteger(json["usage"], path, "usage"),
    };
  },

  serialize(value: HarborBudgetCell): any {
    return {
      ...extraProperties(value, [
        "backend",
        "budget",
        "clipped",
        "effective",
        "key",
        "organizationLimit",
        "overLimit",
        "product",
        "scope",
        "status",
        "usage",
      ]),
      backend: value.backend,
      budget: value.budget,
      clipped: value.clipped,
      effective: value.effective,
      key: value.key,
      organization_limit: value.organizationLimit,
      over_limit: value.overLimit,
      product:
        value.product != null
          ? VolumeProductSerializer.serialize(value.product)
          : value.product,
      scope: StorageLimitScopeSerializer.serialize(value.scope),
      status: QuotaStatusSerializer.serialize(value.status),
      usage: value.usage,
    };
  },
};
