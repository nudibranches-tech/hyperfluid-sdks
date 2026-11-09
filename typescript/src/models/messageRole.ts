// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Role of a normalized chat message. Opencode emits `user` / `assistant`;
 * anything else (system, tool) is collapsed to `assistant` for the MVP
 * rendering, which only distinguishes the two bubbles.
 */
export const MessageRole = {
  User: "user",
  Assistant: "assistant",
} as const;
export type MessageRole = (typeof MessageRole)[keyof typeof MessageRole];

/** Converts `MessageRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessageRoleSerializer = {
  parse(json: any, path = "$"): MessageRole {
    return decodeString(json, path) as MessageRole;
  },

  serialize(value: MessageRole | (string & {})): any {
    return value;
  },
};
