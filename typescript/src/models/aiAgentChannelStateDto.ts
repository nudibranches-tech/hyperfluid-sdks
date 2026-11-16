// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AiAgentChannelPhaseDto,
  AiAgentChannelPhaseDtoSerializer,
} from "./aiAgentChannelPhaseDto.js";
/**
 * One channel's state: `configured` is the block present AND its interface
 * listed; the rest is `status.channels.<channel>` as the operator stored it.
 */
export interface AiAgentChannelStateDto {
  configured: boolean;
  /** Matrix only: the device the bot lives on. */
  deviceId?: string | null | undefined;
  /** The bot's identity on the network (MXID, `<bot user>@<team>`…), once known. */
  identity?: string | null | undefined;
  lastEventAt?: Date | null | undefined;
  message?: string | null | undefined;
  phase?: (AiAgentChannelPhaseDto | (string & {})) | null | undefined;
  /**
   * The state below answers the agent's current spec: the operator has
   * reconciled it, and the channel gateway runs the configuration rendered for
   * it (or the operator decided this channel's state itself, e.g. refused it).
   * Until then `phase` may describe the configuration from before the last
   * write. Wait for this, then read `phase`.
   */
  settled: boolean;
}

/** Converts `AiAgentChannelStateDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentChannelStateDtoSerializer = {
  parse(json: any, path = "$"): AiAgentChannelStateDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "configured",
        "device_id",
        "identity",
        "last_event_at",
        "message",
        "phase",
        "settled",
      ]),
      configured: decodeBoolean(json["configured"], path, "configured"),
      deviceId:
        json["device_id"] != null
          ? decodeString(json["device_id"], path, "device_id")
          : json["device_id"],
      identity:
        json["identity"] != null
          ? decodeString(json["identity"], path, "identity")
          : json["identity"],
      lastEventAt:
        json["last_event_at"] != null
          ? decodeDateTime(json["last_event_at"], path, "last_event_at")
          : json["last_event_at"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      phase:
        json["phase"] != null
          ? AiAgentChannelPhaseDtoSerializer.parse(
              json["phase"],
              decodePath(path, "phase")
            )
          : json["phase"],
      settled: decodeBoolean(json["settled"], path, "settled"),
    };
  },

  serialize(value: AiAgentChannelStateDto): any {
    return {
      ...extraProperties(value, [
        "configured",
        "deviceId",
        "identity",
        "lastEventAt",
        "message",
        "phase",
        "settled",
      ]),
      configured: value.configured,
      device_id: value.deviceId,
      identity: value.identity,
      last_event_at: value.lastEventAt,
      message: value.message,
      phase:
        value.phase != null
          ? AiAgentChannelPhaseDtoSerializer.serialize(value.phase)
          : value.phase,
      settled: value.settled,
    };
  },
};
