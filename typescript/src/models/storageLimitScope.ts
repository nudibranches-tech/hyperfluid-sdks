// this file is @generated
import { decodeString } from "../decode.js";
/** The level a cell sits at. */
export const StorageLimitScope = {
  Backend: "backend",
  Product: "product",
  BackendProduct: "backend_product",
  MaxVolumeGb: "max_volume_gb",
  MaxVolumes: "max_volumes",
  Total: "total",
} as const;
export type StorageLimitScope =
  (typeof StorageLimitScope)[keyof typeof StorageLimitScope];

/** Converts `StorageLimitScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const StorageLimitScopeSerializer = {
  parse(json: any, path = "$"): StorageLimitScope {
    return decodeString(json, path) as StorageLimitScope;
  },

  serialize(value: StorageLimitScope | (string & {})): any {
    return value;
  },
};
