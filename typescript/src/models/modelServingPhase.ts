// this file is @generated
import { decodeString } from "../decode.js";
/** Phase of the ModelServing lifecycle. */
export const ModelServingPhase = {
  Pending: "Pending",
  Provisioning: "Provisioning",
  Ready: "Ready",
  Failed: "Failed",
  Terminating: "Terminating",
  Disabled: "Disabled",
} as const;
export type ModelServingPhase =
  | (typeof ModelServingPhase)[keyof typeof ModelServingPhase]
  | (string & {});

/** Converts `ModelServingPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelServingPhaseSerializer = {
  parse(json: any, path = "$"): ModelServingPhase {
    return decodeString(json, path);
  },

  serialize(value: ModelServingPhase): any {
    return value;
  },
};
