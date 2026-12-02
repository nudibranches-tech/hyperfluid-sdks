// this file is @generated
import { decodeString } from "../decode.js";

export const ContainerAppArgocdState = {
  NotTracked: "not_tracked",
  Tracked: "tracked",
  Unresolved: "unresolved",
} as const;
export type ContainerAppArgocdState =
  (typeof ContainerAppArgocdState)[keyof typeof ContainerAppArgocdState];

/** Converts `ContainerAppArgocdState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppArgocdStateSerializer = {
  parse(json: any, path = "$"): ContainerAppArgocdState {
    return decodeString(json, path) as ContainerAppArgocdState;
  },

  serialize(value: ContainerAppArgocdState | (string & {})): any {
    return value;
  },
};
