// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How a desktop is reached, or was: a new start is always Bluewarp
 * (ADR-0097).
 */
export const DesktopTransport = {
  Bluewarp: "bluewarp",
  Rdp: "rdp",
} as const;
export type DesktopTransport = (typeof DesktopTransport)[keyof typeof DesktopTransport];

/** Converts `DesktopTransport` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesktopTransportSerializer = {
  parse(json: any, path = "$"): DesktopTransport {
    return decodeString(json, path) as DesktopTransport;
  },

  serialize(value: DesktopTransport | (string & {})): any {
    return value;
  },
};
