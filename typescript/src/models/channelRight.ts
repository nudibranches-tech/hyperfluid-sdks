// this file is @generated
import { decodeString } from "../decode.js";
/** A right an organization may allow: a grant name of Bluewarp's token. Every right is signable today. */
export const ChannelRight = {
  ClipboardToHost: "clipboard_to_host",
  ClipboardFromHost: "clipboard_from_host",
  FileToHost: "file_to_host",
  FileFromHost: "file_from_host",
  AudioOut: "audio_out",
  AudioIn: "audio_in",
  DisplayResize: "display_resize",
  DriveToHost: "drive_to_host",
  DriveFromHost: "drive_from_host",
} as const;
export type ChannelRight = (typeof ChannelRight)[keyof typeof ChannelRight];

/** Converts `ChannelRight` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelRightSerializer = {
  parse(json: any, path = "$"): ChannelRight {
    return decodeString(json, path) as ChannelRight;
  },

  serialize(value: ChannelRight | (string & {})): any {
    return value;
  },
};
