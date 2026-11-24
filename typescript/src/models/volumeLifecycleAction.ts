// this file is @generated
import { decodeString } from "../decode.js";
/** What happened to a volume (ADR-0060 D-K). */
export const VolumeLifecycleAction = {
  Created: "created",
  Resized: "resized",
  Attached: "attached",
  Detached: "detached",
  Deleted: "deleted",
} as const;
export type VolumeLifecycleAction =
  (typeof VolumeLifecycleAction)[keyof typeof VolumeLifecycleAction];

/** Converts `VolumeLifecycleAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeLifecycleActionSerializer = {
  parse(json: any, path = "$"): VolumeLifecycleAction {
    return decodeString(json, path) as VolumeLifecycleAction;
  },

  serialize(value: VolumeLifecycleAction | (string & {})): any {
    return value;
  },
};
