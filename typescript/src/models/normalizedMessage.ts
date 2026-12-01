// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type MessagePart, MessagePartSerializer } from "./messagePart.js";
import { type MessageRetry, MessageRetrySerializer } from "./messageRetry.js";
import { type MessageRole, MessageRoleSerializer } from "./messageRole.js";
/**
 * A chat message in the stable shape the React panel renders. The BFF
 * normalizes opencode's `{ info, parts }` envelope into this so the frontend
 * never has to know opencode's wire schema (and so an opencode upgrade can't
 * silently reshape the chat). `content` stays for a quick text-only render;
 * `parts` carries the full ordered agentic stream.
 */
export interface NormalizedMessage {
  /**
   * Whether opencode marked the message finished (`info.time.completed`).
   * `false` on the assistant message of a turn still streaming — the UI
   * uses this to decide which message hosts the live thinking indicator,
   * so a follow-up send can't briefly animate the PREVIOUS turn's message.
   */
  completed: boolean;
  /** Concatenated text of every `text` part, in order. */
  content: string;
  /** Cost in USD for the turn, if reported. */
  cost?: number | null | undefined;
  /** ISO-8601 timestamp derived from opencode's `info.time.created` (epoch ms). */
  createdAt: string;
  /**
   * Human-readable failure of the turn, when opencode aborted it
   * (`info.error`, e.g. a provider rejecting the API key). The UI renders it
   * as an error callout in the assistant bubble — without this, a failed
   * turn shows as an EMPTY assistant message and looks like a mystery
   * instead of an actionable error.
   */
  error?: string | null | undefined;
  /** Opencode message id (`msg_...`). */
  id: string;
  /** Ordered agentic parts: prose, reasoning, tool calls, patches. */
  parts: MessagePart[];
  retry?: MessageRetry | null | undefined;
  role: MessageRole | (string & {});
  sessionId: string;
  /** Total tokens for the turn, if opencode reported a step-finish. */
  tokens?: number | null | undefined;
}

/** Converts `NormalizedMessage` values from (`parse`) and to (`serialize`) their JSON form. */
export const NormalizedMessageSerializer = {
  parse(json: any, path = "$"): NormalizedMessage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "completed",
        "content",
        "cost",
        "created_at",
        "error",
        "id",
        "parts",
        "retry",
        "role",
        "session_id",
        "tokens",
      ]),
      completed: decodeBoolean(json["completed"], path, "completed"),
      content: decodeString(json["content"], path, "content"),
      cost:
        json["cost"] != null ? decodeNumber(json["cost"], path, "cost") : json["cost"],
      createdAt: decodeString(json["created_at"], path, "created_at"),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      id: decodeString(json["id"], path, "id"),
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        MessagePartSerializer.parse(item, decodePath(p, i))
      ),
      retry:
        json["retry"] != null
          ? MessageRetrySerializer.parse(json["retry"], decodePath(path, "retry"))
          : json["retry"],
      role: MessageRoleSerializer.parse(json["role"], decodePath(path, "role")),
      sessionId: decodeString(json["session_id"], path, "session_id"),
      tokens:
        json["tokens"] != null
          ? decodeInteger(json["tokens"], path, "tokens")
          : json["tokens"],
    };
  },

  serialize(value: NormalizedMessage): any {
    return {
      ...extraProperties(value, [
        "completed",
        "content",
        "cost",
        "createdAt",
        "error",
        "id",
        "parts",
        "retry",
        "role",
        "sessionId",
        "tokens",
      ]),
      completed: value.completed,
      content: value.content,
      cost: value.cost,
      created_at: value.createdAt,
      error: value.error,
      id: value.id,
      parts: value.parts.map((item: any) => MessagePartSerializer.serialize(item)),
      retry:
        value.retry != null ? MessageRetrySerializer.serialize(value.retry) : value.retry,
      role: MessageRoleSerializer.serialize(value.role),
      session_id: value.sessionId,
      tokens: value.tokens,
    };
  },
};
