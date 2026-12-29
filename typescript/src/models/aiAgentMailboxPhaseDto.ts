// this file is @generated
import { decodeString } from "../decode.js";
/** Phase of the agent's mailbox, in managed mode. */
export const AiAgentMailboxPhaseDto = {
  Provisioning: "provisioning",
  Ready: "ready",
  Error: "error",
} as const;
export type AiAgentMailboxPhaseDto =
  (typeof AiAgentMailboxPhaseDto)[keyof typeof AiAgentMailboxPhaseDto];

/** Converts `AiAgentMailboxPhaseDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMailboxPhaseDtoSerializer = {
  parse(json: any, path = "$"): AiAgentMailboxPhaseDto {
    return decodeString(json, path) as AiAgentMailboxPhaseDto;
  },

  serialize(value: AiAgentMailboxPhaseDto | (string & {})): any {
    return value;
  },
};
