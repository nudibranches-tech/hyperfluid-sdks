// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How a desktop is reached. One per desktop per boot: the other stack is
 * installed and masked, and its network path is closed (C-BW-MODE-1).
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
