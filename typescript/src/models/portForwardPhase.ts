// this file is @generated
import { decodeString } from "../decode.js";
/** Which moment of a port-forward session a [`PortForwardLog`] records. */
export const PortForwardPhase = {
  Opened: "opened",
  Active: "active",
  Closed: "closed",
} as const;
export type PortForwardPhase = (typeof PortForwardPhase)[keyof typeof PortForwardPhase];

/** Converts `PortForwardPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortForwardPhaseSerializer = {
  parse(json: any, path = "$"): PortForwardPhase {
    return decodeString(json, path) as PortForwardPhase;
  },

  serialize(value: PortForwardPhase | (string & {})): any {
    return value;
  },
};
