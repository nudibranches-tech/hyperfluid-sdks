// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Delivery kinds, all three delivered end to end. The two webhook kinds share
 * one transport (an HTTPS POST to a capability URL) and differ only in payload
 * shape, so they differ here only by the host their URL must be on.
 */
export const ChannelKind = {
  Email: "email",
  SlackWebhook: "slack_webhook",
  DiscordWebhook: "discord_webhook",
} as const;
export type ChannelKind = (typeof ChannelKind)[keyof typeof ChannelKind] | (string & {});

/** Converts `ChannelKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelKindSerializer = {
  parse(json: any, path = "$"): ChannelKind {
    return decodeString(json, path);
  },

  serialize(value: ChannelKind): any {
    return value;
  },
};
