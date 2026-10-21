// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Mail activity counters as reported by the agent runtime. In-memory on the
 * pod: they reset on restart (persistent activity is a later milestone).
 */
export interface AiAgentMailStatsResponse {
  /** Whether the runtime has the mail interface configured. */
  enabled: boolean;
  /**
   * Messages that could not be handled: an error reply, or a reply given up on
   * after its send failed repeatedly. NOT incremented while a reply is still
   * being retried — see `undelivered` for that.
   */
  errors: number;
  /** Messages dropped by the sender allowlist. */
  ignoredSenders: number;
  /** RFC3339 timestamp of the last successful reply. */
  lastReplyAt?: string | null | undefined;
  /** Messages fetched and processed, whatever the outcome. */
  received: number;
  /** Answers emailed back. */
  replied: number;
  /**
   * Replies generated but not yet delivered, waiting on a send that keeps
   * failing. A gauge, not a counter: it returns to zero when they go out or are
   * given up on (at which point `errors` counts one).
   *
   * `serde(default)` so a console talking to an agent from before this field
   * existed — mid-rollout — reads zero instead of failing the whole response.
   */
  undelivered?: number | undefined;
}

/** Converts `AiAgentMailStatsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMailStatsResponseSerializer = {
  parse(json: any, path = "$"): AiAgentMailStatsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "enabled",
        "errors",
        "ignored_senders",
        "last_reply_at",
        "received",
        "replied",
        "undelivered",
      ]),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      errors: decodeInteger(json["errors"], path, "errors"),
      ignoredSenders: decodeInteger(json["ignored_senders"], path, "ignored_senders"),
      lastReplyAt:
        json["last_reply_at"] != null
          ? decodeString(json["last_reply_at"], path, "last_reply_at")
          : json["last_reply_at"],
      received: decodeInteger(json["received"], path, "received"),
      replied: decodeInteger(json["replied"], path, "replied"),
      undelivered:
        json["undelivered"] != null
          ? decodeInteger(json["undelivered"], path, "undelivered")
          : undefined,
    };
  },

  serialize(value: AiAgentMailStatsResponse): any {
    return {
      ...extraProperties(value, [
        "enabled",
        "errors",
        "ignoredSenders",
        "lastReplyAt",
        "received",
        "replied",
        "undelivered",
      ]),
      enabled: value.enabled,
      errors: value.errors,
      ignored_senders: value.ignoredSenders,
      last_reply_at: value.lastReplyAt,
      received: value.received,
      replied: value.replied,
      undelivered: value.undelivered,
    };
  },
};
