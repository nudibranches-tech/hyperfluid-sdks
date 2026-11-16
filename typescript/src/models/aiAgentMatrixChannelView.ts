// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type AiAgentChannelStateDto,
  AiAgentChannelStateDtoSerializer,
} from "./aiAgentChannelStateDto.js";
import {
  type AiAgentMatrixChannelConfig,
  AiAgentMatrixChannelConfigSerializer,
} from "./aiAgentMatrixChannelConfig.js";

export interface AiAgentMatrixChannelView {
  config?: AiAgentMatrixChannelConfig | null | undefined;
  /** A re-login was requested and the bot has not reconnected since. */
  reloginPending: boolean;
  /**
   * The bot's session ended after its first device and logging in again needs
   * a request: `POST …/channels/matrix/relogin`.
   */
  reloginRequired: boolean;
  state: AiAgentChannelStateDto;
}

/** Converts `AiAgentMatrixChannelView` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMatrixChannelViewSerializer = {
  parse(json: any, path = "$"): AiAgentMatrixChannelView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "relogin_pending",
        "relogin_required",
        "state",
      ]),
      config:
        json["config"] != null
          ? AiAgentMatrixChannelConfigSerializer.parse(
              json["config"],
              decodePath(path, "config")
            )
          : json["config"],
      reloginPending: decodeBoolean(json["relogin_pending"], path, "relogin_pending"),
      reloginRequired: decodeBoolean(json["relogin_required"], path, "relogin_required"),
      state: AiAgentChannelStateDtoSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
    };
  },

  serialize(value: AiAgentMatrixChannelView): any {
    return {
      ...extraProperties(value, ["config", "reloginPending", "reloginRequired", "state"]),
      config:
        value.config != null
          ? AiAgentMatrixChannelConfigSerializer.serialize(value.config)
          : value.config,
      relogin_pending: value.reloginPending,
      relogin_required: value.reloginRequired,
      state: AiAgentChannelStateDtoSerializer.serialize(value.state),
    };
  },
};
