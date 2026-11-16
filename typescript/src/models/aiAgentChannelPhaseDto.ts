// this file is @generated
import { decodeString } from "../decode.js";
/** A channel's phase, as its gateway reports it. */
export const AiAgentChannelPhaseDto = {
  Connecting: "Connecting",
  Connected: "Connected",
  NeedsLogin: "NeedsLogin",
  Degraded: "Degraded",
  Disabled: "Disabled",
} as const;
export type AiAgentChannelPhaseDto =
  (typeof AiAgentChannelPhaseDto)[keyof typeof AiAgentChannelPhaseDto];

/** Converts `AiAgentChannelPhaseDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentChannelPhaseDtoSerializer = {
  parse(json: any, path = "$"): AiAgentChannelPhaseDto {
    return decodeString(json, path) as AiAgentChannelPhaseDto;
  },

  serialize(value: AiAgentChannelPhaseDto | (string & {})): any {
    return value;
  },
};
