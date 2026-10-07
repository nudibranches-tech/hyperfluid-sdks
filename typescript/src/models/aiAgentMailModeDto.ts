// this file is @generated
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
  | (typeof AiAgentMailModeDto)[keyof typeof AiAgentMailModeDto]
  | (string & {});

/** Converts `AiAgentMailModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMailModeDtoSerializer = {
  parse(json: any): AiAgentMailModeDto {
    return json;
  },

  serialize(value: AiAgentMailModeDto): any {
    return value;
  },
};
