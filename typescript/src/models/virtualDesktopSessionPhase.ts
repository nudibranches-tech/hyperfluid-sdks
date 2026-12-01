// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which step of a virtual desktop session a [`VirtualDesktopSessionLog`]
 * records.
 */
export const VirtualDesktopSessionPhase = {
  Authorized: "authorized",
  Started: "started",
  Ended: "ended",
  BreakGlass: "break_glass",
} as const;
export type VirtualDesktopSessionPhase =
  (typeof VirtualDesktopSessionPhase)[keyof typeof VirtualDesktopSessionPhase];

/** Converts `VirtualDesktopSessionPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopSessionPhaseSerializer = {
  parse(json: any, path = "$"): VirtualDesktopSessionPhase {
    return decodeString(json, path) as VirtualDesktopSessionPhase;
  },

  serialize(value: VirtualDesktopSessionPhase | (string & {})): any {
    return value;
  },
};
