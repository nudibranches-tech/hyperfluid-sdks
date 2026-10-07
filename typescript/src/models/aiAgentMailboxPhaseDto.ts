// this file is @generated
/**
 * Managed-mode mailbox phase (PRD-006 FR7), mirroring the owned
 * `MailAccount`'s status.
 */
export const AiAgentMailboxPhaseDto = {
  Provisioning: "provisioning",
  Ready: "ready",
  Error: "error",
} as const;
export type AiAgentMailboxPhaseDto =
  | (typeof AiAgentMailboxPhaseDto)[keyof typeof AiAgentMailboxPhaseDto]
  | (string & {});

/** Converts `AiAgentMailboxPhaseDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMailboxPhaseDtoSerializer = {
  parse(json: any): AiAgentMailboxPhaseDto {
    return json;
  },

  serialize(value: AiAgentMailboxPhaseDto): any {
    return value;
  },
};
