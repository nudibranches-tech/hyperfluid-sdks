// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MessageAttachment,
  MessageAttachmentSerializer,
} from "./messageAttachment.js";

export interface PostMessageRequest {
  /**
   * opencode agent/mode to run this turn under (e.g. "build" or "plan").
   * Omitted → opencode uses the session default.
   */
  agent?: string | null | undefined;
  /**
   * Images attached to the turn (pasted / dropped / picked in the composer).
   * Each becomes a `data:` URL `file` part next to the text part. `content`
   * may be empty when at least one attachment is present.
   */
  attachments?: MessageAttachment[] | undefined;
  /** Raw user content; the BFF wraps it in the opencode message envelope. */
  content: string;
  /**
   * Model to run this turn on, as "providerID/modelID" (e.g.
   * "openrouter/<provider>/<model>"). Split on the FIRST slash.
   * Omitted → opencode uses the workstation default model.
   */
  model?: string | null | undefined;
}

/** Converts `PostMessageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PostMessageRequestSerializer = {
  parse(json: any, path = "$"): PostMessageRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["agent", "attachments", "content", "model"]),
      agent:
        json["agent"] != null
          ? decodeString(json["agent"], path, "agent")
          : json["agent"],
      attachments:
        json["attachments"] != null
          ? decodeList(
              json["attachments"],
              path,
              "attachments",
              (item: any, p: string, i: number) =>
                MessageAttachmentSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      content: decodeString(json["content"], path, "content"),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
    };
  },

  serialize(value: PostMessageRequest): any {
    return {
      ...extraProperties(value, ["agent", "attachments", "content", "model"]),
      agent: value.agent,
      attachments:
        value.attachments != null
          ? value.attachments.map((item: any) =>
              MessageAttachmentSerializer.serialize(item)
            )
          : undefined,
      content: value.content,
      model: value.model,
    };
  },
};
