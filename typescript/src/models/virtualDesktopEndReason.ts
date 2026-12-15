// this file is @generated
import { decodeString } from "../decode.js";
/** Why a virtual desktop session ended. */
export const VirtualDesktopEndReason = {
  GatewayEnded: "gateway_ended",
  GatewayLost: "gateway_lost",
  NeverStarted: "never_started",
  ConcurrentStart: "concurrent_start",
  Revoked: "revoked",
  HostEnded: "host_ended",
  HostLost: "host_lost",
  TakenOver: "taken_over",
} as const;
export type VirtualDesktopEndReason =
  (typeof VirtualDesktopEndReason)[keyof typeof VirtualDesktopEndReason];

/** Converts `VirtualDesktopEndReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopEndReasonSerializer = {
  parse(json: any, path = "$"): VirtualDesktopEndReason {
    return decodeString(json, path) as VirtualDesktopEndReason;
  },

  serialize(value: VirtualDesktopEndReason | (string & {})): any {
    return value;
  },
};
