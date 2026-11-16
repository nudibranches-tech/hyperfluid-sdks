// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/** The Discord channel: an application bot token, no privileged intent. */
export interface AiAgentDiscordChannelConfig {
  /** Channel ids the bot answers in; a thread counts when its parent is listed. */
  allowedChannels?: string[] | undefined;
  /**
   * Guild (server) ids, digits. Required and non-empty: the bot leaves every
   * other server.
   */
  allowedGuilds?: string[] | undefined;
  /** User ids the bot answers. */
  allowedUsers?: string[] | undefined;
  /** Id of a `plaintext` secret holding the bot token. Required. */
  botTokenSecretId?: string | null | undefined;
  /** Answer direct messages; takes effect only with `allowed_users`. Absent: off. */
  directMessages?: boolean | null | undefined;
}

/** Converts `AiAgentDiscordChannelConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentDiscordChannelConfigSerializer = {
  parse(json: any, path = "$"): AiAgentDiscordChannelConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowed_channels",
        "allowed_guilds",
        "allowed_users",
        "bot_token_secret_id",
        "direct_messages",
      ]),
      allowedChannels:
        json["allowed_channels"] != null
          ? decodeList(
              json["allowed_channels"],
              path,
              "allowed_channels",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      allowedGuilds:
        json["allowed_guilds"] != null
          ? decodeList(
              json["allowed_guilds"],
              path,
              "allowed_guilds",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      allowedUsers:
        json["allowed_users"] != null
          ? decodeList(
              json["allowed_users"],
              path,
              "allowed_users",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      botTokenSecretId:
        json["bot_token_secret_id"] != null
          ? decodeString(json["bot_token_secret_id"], path, "bot_token_secret_id")
          : json["bot_token_secret_id"],
      directMessages:
        json["direct_messages"] != null
          ? decodeBoolean(json["direct_messages"], path, "direct_messages")
          : json["direct_messages"],
    };
  },

  serialize(value: AiAgentDiscordChannelConfig): any {
    return {
      ...extraProperties(value, [
        "allowedChannels",
        "allowedGuilds",
        "allowedUsers",
        "botTokenSecretId",
        "directMessages",
      ]),
      allowed_channels: value.allowedChannels,
      allowed_guilds: value.allowedGuilds,
      allowed_users: value.allowedUsers,
      bot_token_secret_id: value.botTokenSecretId,
      direct_messages: value.directMessages,
    };
  },
};
