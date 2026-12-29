// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why a direction is or is not open in a session (the mint answer's
 * `channels` summary): the first layer that says no.
 */
export const ChannelState = {
  Allowed: "allowed",
  OffByOrganization: "off_by_organization",
  OffByPlatform: "off_by_platform",
  OffOnThisDesktop: "off_on_this_desktop",
  NotOnThisDesktop: "not_on_this_desktop",
  OffWhileRecording: "off_while_recording",
  NextSession: "next_session",
} as const;
export type ChannelState = (typeof ChannelState)[keyof typeof ChannelState];

/** Converts `ChannelState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelStateSerializer = {
  parse(json: any, path = "$"): ChannelState {
    return decodeString(json, path) as ChannelState;
  },

  serialize(value: ChannelState | (string & {})): any {
    return value;
  },
};
