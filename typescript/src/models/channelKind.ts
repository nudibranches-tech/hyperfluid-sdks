// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Delivery kinds, all delivered end to end. The webhook kinds share one
 * transport (an HTTPS POST to a capability URL) and differ only in payload
 * shape, so they differ here only by the hosts their URL must be on.
 */
export const ChannelKind = {
  Email: "email",
  SlackWebhook: "slack_webhook",
  DiscordWebhook: "discord_webhook",
  TeamsWebhook: "teams_webhook",
  Matrix: "matrix",
} as const;
export type ChannelKind = (typeof ChannelKind)[keyof typeof ChannelKind];

/** Converts `ChannelKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelKindSerializer = {
  parse(json: any, path = "$"): ChannelKind {
    return decodeString(json, path) as ChannelKind;
  },

  serialize(value: ChannelKind | (string & {})): any {
    return value;
  },
};
