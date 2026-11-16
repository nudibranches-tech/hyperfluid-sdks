// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type AiAgentChannelStateDto,
  AiAgentChannelStateDtoSerializer,
} from "./aiAgentChannelStateDto.js";
import {
  type AiAgentDiscordChannelConfig,
  AiAgentDiscordChannelConfigSerializer,
} from "./aiAgentDiscordChannelConfig.js";

export interface AiAgentDiscordChannelView {
  config?: AiAgentDiscordChannelConfig | null | undefined;
  state: AiAgentChannelStateDto;
}

/** Converts `AiAgentDiscordChannelView` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentDiscordChannelViewSerializer = {
  parse(json: any, path = "$"): AiAgentDiscordChannelView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["config", "state"]),
      config:
        json["config"] != null
          ? AiAgentDiscordChannelConfigSerializer.parse(
              json["config"],
              decodePath(path, "config")
            )
          : json["config"],
      state: AiAgentChannelStateDtoSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
    };
  },

  serialize(value: AiAgentDiscordChannelView): any {
    return {
      ...extraProperties(value, ["config", "state"]),
      config:
        value.config != null
          ? AiAgentDiscordChannelConfigSerializer.serialize(value.config)
          : value.config,
      state: AiAgentChannelStateDtoSerializer.serialize(value.state),
    };
  },
};
