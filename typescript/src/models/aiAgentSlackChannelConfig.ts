// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * The Slack channel: a per-agent Slack app in Socket Mode, created from
 * `GET …/channels/slack/manifest`.
 */
export interface AiAgentSlackChannelConfig {
  /** Channel ids (`C…`, `G…`) the bot answers in. */
  allowedChannels?: string[] | undefined;
  /** User ids (`U…`, `W…`) the bot answers. */
  allowedUsers?: string[] | undefined;
  /**
   * Id of a `plaintext` secret holding the app-level token (`xapp-…`, scope
   * `connections:write`). Required.
   */
  appTokenSecretId?: string | null | undefined;
  /** Id of a `plaintext` secret holding the bot token (`xoxb-…`). Required. */
  botTokenSecretId?: string | null | undefined;
  /** Answer direct messages; takes effect only with `allowed_users`. Absent: off. */
  directMessages?: boolean | null | undefined;
  /** The workspace id (`T0123…`). Required: every other workspace is dropped. */
  teamId?: string | null | undefined;
}

/** Converts `AiAgentSlackChannelConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSlackChannelConfigSerializer = {
  parse(json: any, path = "$"): AiAgentSlackChannelConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowed_channels",
        "allowed_users",
        "app_token_secret_id",
        "bot_token_secret_id",
        "direct_messages",
        "team_id",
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
      allowedUsers:
        json["allowed_users"] != null
          ? decodeList(
              json["allowed_users"],
              path,
              "allowed_users",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      appTokenSecretId:
        json["app_token_secret_id"] != null
          ? decodeString(json["app_token_secret_id"], path, "app_token_secret_id")
          : json["app_token_secret_id"],
      botTokenSecretId:
        json["bot_token_secret_id"] != null
          ? decodeString(json["bot_token_secret_id"], path, "bot_token_secret_id")
          : json["bot_token_secret_id"],
      directMessages:
        json["direct_messages"] != null
          ? decodeBoolean(json["direct_messages"], path, "direct_messages")
          : json["direct_messages"],
      teamId:
        json["team_id"] != null
          ? decodeString(json["team_id"], path, "team_id")
          : json["team_id"],
    };
  },

  serialize(value: AiAgentSlackChannelConfig): any {
    return {
      ...extraProperties(value, [
        "allowedChannels",
        "allowedUsers",
        "appTokenSecretId",
        "botTokenSecretId",
        "directMessages",
        "teamId",
      ]),
      allowed_channels: value.allowedChannels,
      allowed_users: value.allowedUsers,
      app_token_secret_id: value.appTokenSecretId,
      bot_token_secret_id: value.botTokenSecretId,
      direct_messages: value.directMessages,
      team_id: value.teamId,
    };
  },
};
