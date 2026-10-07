// this file is @generated
/**
 * Compute engine backing the dock. v1 ships `Slurm` only; the enum is the
 * extension point for a future engine, mirroring the CRD's `ComputeEngine`.
 */
export const ComputeEngineInput = {
  Slurm: "slurm",
} as const;
export type ComputeEngineInput =
  | (typeof ComputeEngineInput)[keyof typeof ComputeEngineInput]
  | (string & {});

/** Converts `ComputeEngineInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComputeEngineInputSerializer = {
  parse(json: any): ComputeEngineInput {
    return json;
  },

  serialize(value: ComputeEngineInput): any {
    return value;
  },
};
