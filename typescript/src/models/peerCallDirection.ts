// this file is @generated
import { decodeString } from "../decode.js";
/** Who called whom. */
export const PeerCallDirection = {
  Inbound: "inbound",
  Outbound: "outbound",
} as const;
export type PeerCallDirection =
  (typeof PeerCallDirection)[keyof typeof PeerCallDirection];

/** Converts `PeerCallDirection` values from (`parse`) and to (`serialize`) their JSON form. */
export const PeerCallDirectionSerializer = {
  parse(json: any, path = "$"): PeerCallDirection {
    return decodeString(json, path) as PeerCallDirection;
  },

  serialize(value: PeerCallDirection | (string & {})): any {
    return value;
  },
};
