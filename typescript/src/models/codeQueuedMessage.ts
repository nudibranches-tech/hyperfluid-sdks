// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CodeMessageAuthor,
  CodeMessageAuthorSerializer,
} from "./codeMessageAuthor.js";
import { type CodeQueueWait, CodeQueueWaitSerializer } from "./codeQueueWait.js";
import {
  type CodeQueuedAttachment,
  CodeQueuedAttachmentSerializer,
} from "./codeQueuedAttachment.js";
/**
 * A message pending in the session's queue: waiting to be sent, or held by
 * the agent, which reads it at its next step.
 */
export interface CodeQueuedMessage {
  agent?: string | null | undefined;
  attachments: CodeQueuedAttachment[];
  author: CodeMessageAuthor;
  /** "Send now" can join it to the running turn. */
  canSteer: boolean;
  /** A slash command that runs with `content` as arguments. */
  command?: string | null | undefined;
  /** The text as it will be sent, line comments included. */
  content: string;
  createdAt: Date;
  effort?: string | null | undefined;
  /**
   * Refused or out of delivery attempts: it will not be sent, and can
   * only be deleted.
   */
  failed: boolean;
  id: string;
  lastError?: string | null | undefined;
  model?: string | null | undefined;
  /**
   * The agent holds it and reads it at its next step: it then moves to the
   * transcript. It can no longer be edited, deleted or reordered.
   */
  steered: boolean;
  wait?: (CodeQueueWait | (string & {})) | null | undefined;
}

/** Converts `CodeQueuedMessage` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeQueuedMessageSerializer = {
  parse(json: any, path = "$"): CodeQueuedMessage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent",
        "attachments",
        "author",
        "can_steer",
        "command",
        "content",
        "created_at",
        "effort",
        "failed",
        "id",
        "last_error",
        "model",
        "steered",
        "wait",
      ]),
      agent:
        json["agent"] != null
          ? decodeString(json["agent"], path, "agent")
          : json["agent"],
      attachments: decodeList(
        json["attachments"],
        path,
        "attachments",
        (item: any, p: string, i: number) =>
          CodeQueuedAttachmentSerializer.parse(item, decodePath(p, i))
      ),
      author: CodeMessageAuthorSerializer.parse(
        json["author"],
        decodePath(path, "author")
      ),
      canSteer: decodeBoolean(json["can_steer"], path, "can_steer"),
      command:
        json["command"] != null
          ? decodeString(json["command"], path, "command")
          : json["command"],
      content: decodeString(json["content"], path, "content"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      effort:
        json["effort"] != null
          ? decodeString(json["effort"], path, "effort")
          : json["effort"],
      failed: decodeBoolean(json["failed"], path, "failed"),
      id: decodeString(json["id"], path, "id"),
      lastError:
        json["last_error"] != null
          ? decodeString(json["last_error"], path, "last_error")
          : json["last_error"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      steered: decodeBoolean(json["steered"], path, "steered"),
      wait:
        json["wait"] != null
          ? CodeQueueWaitSerializer.parse(json["wait"], decodePath(path, "wait"))
          : json["wait"],
    };
  },

  serialize(value: CodeQueuedMessage): any {
    return {
      ...extraProperties(value, [
        "agent",
        "attachments",
        "author",
        "canSteer",
        "command",
        "content",
        "createdAt",
        "effort",
        "failed",
        "id",
        "lastError",
        "model",
        "steered",
        "wait",
      ]),
      agent: value.agent,
      attachments: value.attachments.map((item: any) =>
        CodeQueuedAttachmentSerializer.serialize(item)
      ),
      author: CodeMessageAuthorSerializer.serialize(value.author),
      can_steer: value.canSteer,
      command: value.command,
      content: value.content,
      created_at: value.createdAt,
      effort: value.effort,
      failed: value.failed,
      id: value.id,
      last_error: value.lastError,
      model: value.model,
      steered: value.steered,
      wait:
        value.wait != null ? CodeQueueWaitSerializer.serialize(value.wait) : value.wait,
    };
  },
};
