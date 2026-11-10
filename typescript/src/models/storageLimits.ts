// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject } from "../decode.js";
/**
 * Granular volume limits of an organization: on a plan
 * (`quota_profiles.storage_limits`) and, merged per key on top of it, in the
 * org's `custom_limits.storage_limits`. GiB values, `-1` = unlimited.
 *
 * Backend keys are backend ids (DNS-1123 labels). A key naming no backend of
 * this cluster is inert: a plan is platform-wide. Product keys are the D5
 * product names; only [`VolumeProduct::COUNTED`] products are accepted.
 */
export interface StorageLimits {
  /** GiB per backend id, every counted product together. */
  byBackend?: { [key: string]: number } | undefined;
  /** GiB per product on one backend: `{ backend: { product: GiB } }`. */
  byBackendProduct?: { [key: string]: { [key: string]: number } } | undefined;
  /** GiB per product, every backend together. */
  byProduct?: { [key: string]: number } | undefined;
  /** Largest single volume, in GiB (no instance/replica multiplier). */
  maxVolumeGb?: number | null | undefined;
  /** Number of volumes (each instance, broker or per-replica claim counts). */
  maxVolumes?: number | null | undefined;
}

/** Converts `StorageLimits` values from (`parse`) and to (`serialize`) their JSON form. */
export const StorageLimitsSerializer = {
  parse(json: any, path = "$"): StorageLimits {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "by_backend",
        "by_backend_product",
        "by_product",
        "max_volume_gb",
        "max_volumes",
      ]),
      byBackend:
        json["by_backend"] != null
          ? decodeMap(
              json["by_backend"],
              path,
              "by_backend",
              (entry: any, p: string, key: string) => decodeInteger(entry, p, key)
            )
          : undefined,
      byBackendProduct:
        json["by_backend_product"] != null
          ? decodeMap(
              json["by_backend_product"],
              path,
              "by_backend_product",
              (entry: any, p: string, key: string) =>
                decodeMap(entry, p, key, (entry: any, p: string, key: string) =>
                  decodeInteger(entry, p, key)
                )
            )
          : undefined,
      byProduct:
        json["by_product"] != null
          ? decodeMap(
              json["by_product"],
              path,
              "by_product",
              (entry: any, p: string, key: string) => decodeInteger(entry, p, key)
            )
          : undefined,
      maxVolumeGb:
        json["max_volume_gb"] != null
          ? decodeInteger(json["max_volume_gb"], path, "max_volume_gb")
          : json["max_volume_gb"],
      maxVolumes:
        json["max_volumes"] != null
          ? decodeInteger(json["max_volumes"], path, "max_volumes")
          : json["max_volumes"],
    };
  },

  serialize(value: StorageLimits): any {
    return {
      ...extraProperties(value, [
        "byBackend",
        "byBackendProduct",
        "byProduct",
        "maxVolumeGb",
        "maxVolumes",
      ]),
      by_backend: value.byBackend,
      by_backend_product: value.byBackendProduct,
      by_product: value.byProduct,
      max_volume_gb: value.maxVolumeGb,
      max_volumes: value.maxVolumes,
    };
  },
};
