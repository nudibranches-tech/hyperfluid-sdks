// this file is @generated
import { decodeString } from "../decode.js";
/**
 * L7 protocol of a `ContainerApp` port, mapping to `ServicePort.appProtocol`
 * using the values gateways recognise.
 *
 * Only HTTP for now: the platform ingress terminates HTTP(S) and there is no
 * listener for anything else. `TCPRoute`/`UDPRoute` exposure arrives with the
 * Cilium 1.20 upgrade (#3769), which is when this enum grows.
 */
export const AppProtocol = {
  Http: "http",
} as const;
export type AppProtocol = (typeof AppProtocol)[keyof typeof AppProtocol];

/** Converts `AppProtocol` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppProtocolSerializer = {
  parse(json: any, path = "$"): AppProtocol {
    return decodeString(json, path) as AppProtocol;
  },

  serialize(value: AppProtocol | (string & {})): any {
    return value;
  },
};
