// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Compute engine backing the dock. v1 ships `Slurm` only; the enum is the
 * extension point for a future engine, mirroring the CRD's `ComputeEngine`.
 */
export const ComputeEngineInput = {
  Slurm: "slurm",
} as const;
export type ComputeEngineInput =
  (typeof ComputeEngineInput)[keyof typeof ComputeEngineInput];

/** Converts `ComputeEngineInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComputeEngineInputSerializer = {
  parse(json: any, path = "$"): ComputeEngineInput {
    return decodeString(json, path) as ComputeEngineInput;
  },

  serialize(value: ComputeEngineInput | (string & {})): any {
    return value;
  },
};
