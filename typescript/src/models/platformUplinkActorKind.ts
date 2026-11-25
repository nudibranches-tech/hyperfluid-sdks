// this file is @generated
import { decodeString } from "../decode.js";
/** Who wrote a [`PlatformUplinkEventLog`]. */
export const PlatformUplinkActorKind = {
  PlatformAdmin: "platform_admin",
  Uplink: "uplink",
  Console: "console",
} as const;
export type PlatformUplinkActorKind =
  (typeof PlatformUplinkActorKind)[keyof typeof PlatformUplinkActorKind];

/** Converts `PlatformUplinkActorKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlatformUplinkActorKindSerializer = {
  parse(json: any, path = "$"): PlatformUplinkActorKind {
    return decodeString(json, path) as PlatformUplinkActorKind;
  },

  serialize(value: PlatformUplinkActorKind | (string & {})): any {
    return value;
  },
};
