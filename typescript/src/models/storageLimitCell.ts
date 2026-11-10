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
/** One cell of the organization's limits. */
export interface StorageLimitCell {
  backend?: string | null | undefined;
  /** What applies, `-1` = unlimited. Absent: no limit at this cell. */
  effective?: number | null | undefined;
  /**
   * The key names a backend this cluster does not have: the limit is
   * inert (a plan is platform-wide, so this is legal, just worth a look).
   */
  inert: boolean;
  /** The key in `storage_limits`, e.g. `by_backend.ceph-block`. */
  key: string;
  /**
   * Usage is above the effective limit (a limit lowered below what is in
   * use). Nothing is deleted; the cell just cannot grow.
   */
  overLimit: boolean;
  /**
   * The organization's override, `-1` = unlimited. Absent: none, or the
   * view carries no plan provenance.
   */
  overrideLimit?: number | null | undefined;
  /**
   * The plan's value, `-1` = unlimited. Absent: the plan sets none, or the
   * view carries no plan provenance.
   */
  plan?: number | null | undefined;
  product?: (VolumeProduct | (string & {})) | null | undefined;
  scope: StorageLimitScope | (string & {});
  status: QuotaStatus | (string & {});
  /** `GiB` or `volumes`. */
  unit: string;
  /**
   * What is in use at this cell. Absent for `max_volume_gb` (a per-volume
   * ceiling has no running total).
   */
  usage?: number | null | undefined;
}

/** Converts `StorageLimitCell` values from (`parse`) and to (`serialize`) their JSON form. */
export const StorageLimitCellSerializer = {
  parse(json: any, path = "$"): StorageLimitCell {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backend",
        "effective",
        "inert",
        "key",
        "over_limit",
        "override_limit",
        "plan",
        "product",
        "scope",
        "status",
        "unit",
        "usage",
      ]),
      backend:
        json["backend"] != null
          ? decodeString(json["backend"], path, "backend")
          : json["backend"],
      effective:
        json["effective"] != null
          ? decodeInteger(json["effective"], path, "effective")
          : json["effective"],
      inert: decodeBoolean(json["inert"], path, "inert"),
      key: decodeString(json["key"], path, "key"),
      overLimit: decodeBoolean(json["over_limit"], path, "over_limit"),
      overrideLimit:
        json["override_limit"] != null
          ? decodeInteger(json["override_limit"], path, "override_limit")
          : json["override_limit"],
      plan:
        json["plan"] != null ? decodeInteger(json["plan"], path, "plan") : json["plan"],
      product:
        json["product"] != null
          ? VolumeProductSerializer.parse(json["product"], decodePath(path, "product"))
          : json["product"],
      scope: StorageLimitScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
      status: QuotaStatusSerializer.parse(json["status"], decodePath(path, "status")),
      unit: decodeString(json["unit"], path, "unit"),
      usage:
        json["usage"] != null
          ? decodeInteger(json["usage"], path, "usage")
          : json["usage"],
    };
  },

  serialize(value: StorageLimitCell): any {
    return {
      ...extraProperties(value, [
        "backend",
        "effective",
        "inert",
        "key",
        "overLimit",
        "overrideLimit",
        "plan",
        "product",
        "scope",
        "status",
        "unit",
        "usage",
      ]),
      backend: value.backend,
      effective: value.effective,
      inert: value.inert,
      key: value.key,
      over_limit: value.overLimit,
      override_limit: value.overrideLimit,
      plan: value.plan,
      product:
        value.product != null
          ? VolumeProductSerializer.serialize(value.product)
          : value.product,
      scope: StorageLimitScopeSerializer.serialize(value.scope),
      status: QuotaStatusSerializer.serialize(value.status),
      unit: value.unit,
      usage: value.usage,
    };
  },
};
