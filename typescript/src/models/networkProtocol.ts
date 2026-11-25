// this file is @generated
import { decodeString } from "../decode.js";

export const NetworkProtocol = {
  Tcp: "TCP",
  Udp: "UDP",
  Sctp: "SCTP",
  Icmp: "ICMP",
  Other: "OTHER",
} as const;
export type NetworkProtocol = (typeof NetworkProtocol)[keyof typeof NetworkProtocol];

/** Converts `NetworkProtocol` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkProtocolSerializer = {
  parse(json: any, path = "$"): NetworkProtocol {
    return decodeString(json, path) as NetworkProtocol;
  },

  serialize(value: NetworkProtocol | (string & {})): any {
    return value;
  },
};
