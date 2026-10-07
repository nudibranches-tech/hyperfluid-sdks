// this file is @generated
/** Which workstation surface a recorded agent request came through. */
export const AgentRequestKind = {
  Prompt: "prompt",
  PermissionReply: "permission_reply",
  QuestionReply: "question_reply",
  PermissionPolicyChange: "permission_policy_change",
  InlineEditInstruction: "inline_edit_instruction",
} as const;
export type AgentRequestKind =
  | (typeof AgentRequestKind)[keyof typeof AgentRequestKind]
  | (string & {});

/** Converts `AgentRequestKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AgentRequestKindSerializer = {
  parse(json: any): AgentRequestKind {
    return json;
  },

  serialize(value: AgentRequestKind): any {
    return value;
  },
};
