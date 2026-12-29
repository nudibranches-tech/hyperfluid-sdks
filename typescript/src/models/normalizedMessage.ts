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
 * A chat message in the stable shape the React panel renders. `content` stays for a quick text-only render;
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
  /** ISO-8601 time the message was finished, once it is. */
  completedAt?: string | null | undefined;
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
  /** The user stopped the turn while this message was written. */
  interrupted?: boolean | undefined;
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
        "completed_at",
        "content",
        "cost",
        "created_at",
        "error",
        "id",
        "interrupted",
        "parts",
        "retry",
        "role",
        "session_id",
        "tokens",
      ]),
      completed: decodeBoolean(json["completed"], path, "completed"),
      completedAt:
        json["completed_at"] != null
          ? decodeString(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      content: decodeString(json["content"], path, "content"),
      cost:
        json["cost"] != null ? decodeNumber(json["cost"], path, "cost") : json["cost"],
      createdAt: decodeString(json["created_at"], path, "created_at"),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      id: decodeString(json["id"], path, "id"),
      interrupted:
        json["interrupted"] != null
          ? decodeBoolean(json["interrupted"], path, "interrupted")
          : undefined,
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
        "completedAt",
        "content",
        "cost",
        "createdAt",
        "error",
        "id",
        "interrupted",
        "parts",
        "retry",
        "role",
        "sessionId",
        "tokens",
      ]),
      completed: value.completed,
      completed_at: value.completedAt,
      content: value.content,
      cost: value.cost,
      created_at: value.createdAt,
      error: value.error,
      id: value.id,
      interrupted: value.interrupted,
      parts: value.parts.map((item: any) => MessagePartSerializer.serialize(item)),
      retry:
        value.retry != null ? MessageRetrySerializer.serialize(value.retry) : value.retry,
      role: MessageRoleSerializer.serialize(value.role),
      session_id: value.sessionId,
      tokens: value.tokens,
    };
  },
};
