// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdOperationPhase = {
  Running: "running",
  Succeeded: "succeeded",
  Failed: "failed",
  Error: "error",
  Terminating: "terminating",
} as const;
export type ArgocdOperationPhase =
  (typeof ArgocdOperationPhase)[keyof typeof ArgocdOperationPhase];

/** Converts `ArgocdOperationPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdOperationPhaseSerializer = {
  parse(json: any, path = "$"): ArgocdOperationPhase {
    return decodeString(json, path) as ArgocdOperationPhase;
  },

  serialize(value: ArgocdOperationPhase | (string & {})): any {
    return value;
  },
};
