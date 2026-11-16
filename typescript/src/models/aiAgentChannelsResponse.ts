// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type AiAgentChannelLimitsDto,
  AiAgentChannelLimitsDtoSerializer,
} from "./aiAgentChannelLimitsDto.js";
import {
  type AiAgentDiscordChannelView,
  AiAgentDiscordChannelViewSerializer,
} from "./aiAgentDiscordChannelView.js";
import {
  type AiAgentMatrixChannelView,
  AiAgentMatrixChannelViewSerializer,
} from "./aiAgentMatrixChannelView.js";
import {
  type AiAgentSlackChannelView,
  AiAgentSlackChannelViewSerializer,
} from "./aiAgentSlackChannelView.js";
/** Every chat channel of an agent, what every channel route returns. */
export interface AiAgentChannelsResponse {
  /** The chat channels may drive general `hfctl` (set through `PATCH` on the agent). */
  allowPlatformTools: boolean;
  channelLimits?: AiAgentChannelLimitsDto | null | undefined;
  discord: AiAgentDiscordChannelView;
  matrix: AiAgentMatrixChannelView;
  slack: AiAgentSlackChannelView;
}

/** Converts `AiAgentChannelsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentChannelsResponseSerializer = {
  parse(json: any, path = "$"): AiAgentChannelsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow_platform_tools",
        "channel_limits",
        "discord",
        "matrix",
        "slack",
      ]),
      allowPlatformTools: decodeBoolean(
        json["allow_platform_tools"],
        path,
        "allow_platform_tools"
      ),
      channelLimits:
        json["channel_limits"] != null
          ? AiAgentChannelLimitsDtoSerializer.parse(
              json["channel_limits"],
              decodePath(path, "channel_limits")
            )
          : json["channel_limits"],
      discord: AiAgentDiscordChannelViewSerializer.parse(
        json["discord"],
        decodePath(path, "discord")
      ),
      matrix: AiAgentMatrixChannelViewSerializer.parse(
        json["matrix"],
        decodePath(path, "matrix")
      ),
      slack: AiAgentSlackChannelViewSerializer.parse(
        json["slack"],
        decodePath(path, "slack")
      ),
    };
  },

  serialize(value: AiAgentChannelsResponse): any {
    return {
      ...extraProperties(value, [
        "allowPlatformTools",
        "channelLimits",
        "discord",
        "matrix",
        "slack",
      ]),
      allow_platform_tools: value.allowPlatformTools,
      channel_limits:
        value.channelLimits != null
          ? AiAgentChannelLimitsDtoSerializer.serialize(value.channelLimits)
          : value.channelLimits,
      discord: AiAgentDiscordChannelViewSerializer.serialize(value.discord),
      matrix: AiAgentMatrixChannelViewSerializer.serialize(value.matrix),
      slack: AiAgentSlackChannelViewSerializer.serialize(value.slack),
    };
  },
};
