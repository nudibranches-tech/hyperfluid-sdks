// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What the operator last reported of an `HfVolume`'s phase, as the console
 * serves it: a closed list, so the generated TypeScript type is an exhaustive
 * union. The operator's open phase enum folds a phase this build does not
 * know into `Pending` before it reaches the wire.
 */
export const HfVolumePhase = {
  Pending: "Pending",
  Provisioning: "Provisioning",
  Available: "Available",
  Attached: "Attached",
  Lost: "Lost",
  Failed: "Failed",
  Deleting: "Deleting",
} as const;
export type HfVolumePhase = (typeof HfVolumePhase)[keyof typeof HfVolumePhase];

/** Converts `HfVolumePhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfVolumePhaseSerializer = {
  parse(json: any, path = "$"): HfVolumePhase {
    return decodeString(json, path) as HfVolumePhase;
  },

  serialize(value: HfVolumePhase | (string & {})): any {
    return value;
  },
};
