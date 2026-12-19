// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CodeSessionSummary,
  CodeSessionSummarySerializer,
} from "./codeSessionSummary.js";
import { type CodeSetupDto, CodeSetupDtoSerializer } from "./codeSetupDto.js";

export interface CodeSessionResponse extends CodeSessionSummary {
  /**
   * Prompts that will never be delivered (out of attempts, or refused by
   * a rule), kept until the queue's 72-hour sweep.
   */
  failedPrompts: number;
  /** Status detail from the operator (why a session failed…). */
  message?: string | null | undefined;
  /** Default model of the session, `<provider>/<model>`. */
  model?: string | null | undefined;
  /** Prompts waiting for the sandbox to be ready. */
  queuedPrompts: number;
  /**
   * A retry was requested and the operator has not acted on it yet (for at
   * most two minutes): the phase still shows the failure.
   */
  retryPending: boolean;
  setup?: CodeSetupDto | null | undefined;
}

/** Converts `CodeSessionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionResponseSerializer = {
  parse(json: any, path = "$"): CodeSessionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "failed_prompts",
        "message",
        "model",
        "queued_prompts",
        "retry_pending",
        "setup",
        "access",
        "activity",
        "created_at",
        "environment",
        "expires_at",
        "forked_from",
        "id",
        "is_owner",
        "last_activity_at",
        "name",
        "owner",
        "permission_mode",
        "phase",
        "profile",
        "purpose",
        "repositories",
        "suspended",
        "suspended_reason",
        "title",
        "title_source",
        "unregistered",
        "visibility",
      ]),
      ...pickProperties(CodeSessionSummarySerializer.parse(json, path), [
        "access",
        "activity",
        "createdAt",
        "environment",
        "expiresAt",
        "forkedFrom",
        "id",
        "isOwner",
        "lastActivityAt",
        "name",
        "owner",
        "permissionMode",
        "phase",
        "profile",
        "purpose",
        "repositories",
        "suspended",
        "suspendedReason",
        "title",
        "titleSource",
        "unregistered",
        "visibility",
      ]),
      failedPrompts: decodeInteger(json["failed_prompts"], path, "failed_prompts"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      queuedPrompts: decodeInteger(json["queued_prompts"], path, "queued_prompts"),
      retryPending: decodeBoolean(json["retry_pending"], path, "retry_pending"),
      setup:
        json["setup"] != null
          ? CodeSetupDtoSerializer.parse(json["setup"], decodePath(path, "setup"))
          : json["setup"],
    };
  },

  serialize(value: CodeSessionResponse): any {
    return {
      ...extraProperties(value, [
        "failedPrompts",
        "message",
        "model",
        "queuedPrompts",
        "retryPending",
        "setup",
        "access",
        "activity",
        "createdAt",
        "environment",
        "expiresAt",
        "forkedFrom",
        "id",
        "isOwner",
        "lastActivityAt",
        "name",
        "owner",
        "permissionMode",
        "phase",
        "profile",
        "purpose",
        "repositories",
        "suspended",
        "suspendedReason",
        "title",
        "titleSource",
        "unregistered",
        "visibility",
      ]),
      ...pickProperties(CodeSessionSummarySerializer.serialize(value), [
        "access",
        "activity",
        "created_at",
        "environment",
        "expires_at",
        "forked_from",
        "id",
        "is_owner",
        "last_activity_at",
        "name",
        "owner",
        "permission_mode",
        "phase",
        "profile",
        "purpose",
        "repositories",
        "suspended",
        "suspended_reason",
        "title",
        "title_source",
        "unregistered",
        "visibility",
      ]),
      failed_prompts: value.failedPrompts,
      message: value.message,
      model: value.model,
      queued_prompts: value.queuedPrompts,
      retry_pending: value.retryPending,
      setup:
        value.setup != null ? CodeSetupDtoSerializer.serialize(value.setup) : value.setup,
    };
  },
};
