// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How the mailbox is provisioned (ADR-0027 / PRD-006). `External` is the
 * default: the create-agent payload predating this field (or one that omits
 * `mode`) keeps today's bring-your-own behaviour.
 */
export const AiAgentMailModeDto = {
  External: "external",
  Managed: "managed",
} as const;
export type AiAgentMailModeDto =
  (typeof AiAgentMailModeDto)[keyof typeof AiAgentMailModeDto];

/** Converts `AiAgentMailModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMailModeDtoSerializer = {
  parse(json: any, path = "$"): AiAgentMailModeDto {
    return decodeString(json, path) as AiAgentMailModeDto;
  },

  serialize(value: AiAgentMailModeDto | (string & {})): any {
    return value;
  },
};
