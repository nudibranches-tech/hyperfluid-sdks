// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A capability of a Bluewarp session (Bluewarp's grant names). `view`, `control` and the
 * clipboard, file, `audio_out`, `audio_in`, `display_resize` and drive grants can be given; `usb`
 * is listed and cannot be given yet.
 */
export const BluewarpGrant = {
  View: "view",
  Control: "control",
  ClipboardToHost: "clipboard_to_host",
  ClipboardFromHost: "clipboard_from_host",
  FileToHost: "file_to_host",
  FileFromHost: "file_from_host",
  AudioOut: "audio_out",
  AudioIn: "audio_in",
  DisplayResize: "display_resize",
  DriveToHost: "drive_to_host",
  DriveFromHost: "drive_from_host",
  Usb: "usb",
} as const;
export type BluewarpGrant = (typeof BluewarpGrant)[keyof typeof BluewarpGrant];

/** Converts `BluewarpGrant` values from (`parse`) and to (`serialize`) their JSON form. */
export const BluewarpGrantSerializer = {
  parse(json: any, path = "$"): BluewarpGrant {
    return decodeString(json, path) as BluewarpGrant;
  },

  serialize(value: BluewarpGrant | (string & {})): any {
    return value;
  },
};
