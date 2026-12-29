// this file is @generated
import { decodeString } from "../decode.js";
/** The dimensions that can be capacity-constrained. */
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
