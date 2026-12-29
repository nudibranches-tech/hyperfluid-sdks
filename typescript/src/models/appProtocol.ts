// this file is @generated
import { decodeString } from "../decode.js";
/**
 * L7 protocol of a `ContainerApp` port, mapping to `ServicePort.appProtocol`
 * using the values gateways recognise.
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
