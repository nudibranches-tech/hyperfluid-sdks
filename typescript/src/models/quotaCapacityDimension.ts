// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The dimensions that can be capacity-constrained.
 *
 * Profile limits use integer columns (`max_vcpu` cores, `max_ram_gb` GiB,
 * `max_storage_gb` GiB, `max_gpus` devices). [`QuotaProfile::capacity_limit`]
 * converts them to the canonical units used throughout the enforcement path.
 *
 * Not every dimension is measured the same way, and that difference is
 * load-bearing — see [`QuotaCapacityDimension::COMPUTE`].
 */
export const QuotaCapacityDimension = {
  Vcpu: "vcpu",
  Ram: "ram",
  Storage: "storage",
  Gpu: "gpu",
} as const;
export type QuotaCapacityDimension =
  (typeof QuotaCapacityDimension)[keyof typeof QuotaCapacityDimension];

/** Converts `QuotaCapacityDimension` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaCapacityDimensionSerializer = {
  parse(json: any, path = "$"): QuotaCapacityDimension {
    return decodeString(json, path) as QuotaCapacityDimension;
  },

  serialize(value: QuotaCapacityDimension | (string & {})): any {
    return value;
  },
};
