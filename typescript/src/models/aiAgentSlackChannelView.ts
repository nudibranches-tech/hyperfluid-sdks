// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type AiAgentChannelStateDto,
  AiAgentChannelStateDtoSerializer,
} from "./aiAgentChannelStateDto.js";
import {
  type AiAgentSlackChannelConfig,
  AiAgentSlackChannelConfigSerializer,
} from "./aiAgentSlackChannelConfig.js";

export interface AiAgentSlackChannelView {
  config?: AiAgentSlackChannelConfig | null | undefined;
  state: AiAgentChannelStateDto;
}

/** Converts `AiAgentSlackChannelView` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSlackChannelViewSerializer = {
  parse(json: any, path = "$"): AiAgentSlackChannelView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["config", "state"]),
      config:
        json["config"] != null
          ? AiAgentSlackChannelConfigSerializer.parse(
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

  serialize(value: AiAgentSlackChannelView): any {
    return {
      ...extraProperties(value, ["config", "state"]),
      config:
        value.config != null
          ? AiAgentSlackChannelConfigSerializer.serialize(value.config)
          : value.config,
      state: AiAgentChannelStateDtoSerializer.serialize(value.state),
    };
  },
};
