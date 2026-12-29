// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A family of session channels, by the name the host and the platform use
 * (`status.read.channels`, `status.desktop.bluewarp.channels`).
 */
export const ChannelFamily = {
  Clipboard: "clipboard",
  File: "file",
  Audio: "audio",
  Microphone: "microphone",
  Display: "display",
  Drive: "drive",
} as const;
export type ChannelFamily = (typeof ChannelFamily)[keyof typeof ChannelFamily];

/** Converts `ChannelFamily` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelFamilySerializer = {
  parse(json: any, path = "$"): ChannelFamily {
    return decodeString(json, path) as ChannelFamily;
  },

  serialize(value: ChannelFamily | (string & {})): any {
    return value;
  },
};
