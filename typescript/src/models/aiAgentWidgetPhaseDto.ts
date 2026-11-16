// this file is @generated
import { decodeString } from "../decode.js";

export const AiAgentWidgetPhaseDto = {
  NotConfigured: "NotConfigured",
  Active: "Active",
  Disabled: "Disabled",
  AgentStopped: "AgentStopped",
} as const;
export type AiAgentWidgetPhaseDto =
  (typeof AiAgentWidgetPhaseDto)[keyof typeof AiAgentWidgetPhaseDto];

/** Converts `AiAgentWidgetPhaseDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentWidgetPhaseDtoSerializer = {
  parse(json: any, path = "$"): AiAgentWidgetPhaseDto {
    return decodeString(json, path) as AiAgentWidgetPhaseDto;
  },

  serialize(value: AiAgentWidgetPhaseDto | (string & {})): any {
    return value;
  },
};
