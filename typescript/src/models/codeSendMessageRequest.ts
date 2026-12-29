// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AttachmentRef, AttachmentRefSerializer } from "./attachmentRef.js";

export interface CodeSendMessageRequest {
  agent?: string | null | undefined;
  /**
   * Files of any type already uploaded to the session's sandbox (see
   * `code_upload_attachment`), at most 8, 25 MiB each and 50 MiB together.
   * A file the turn's model reads natively (an image to an image model) is
   * read back and sent to it; any other stays where it is, and the prompt
   * names its path.
   */
  attachments?: AttachmentRef[] | undefined;
  /** A `command`-kind slash command to run with `content` as arguments. */
  command?: string | null | undefined;
  /**
   * The prompt, or the arguments of `command`. May be empty when
   * attachments are present.
   */
  content?: string | undefined;
  effort?: string | null | undefined;
  /**
   * The composer sends again a message Stop handed back to it. Sent to an
   * idle agent, it goes before the messages still waiting in the queue.
   */
  handedBack?: boolean | undefined;
  model?: string | null | undefined;
}

/** Converts `CodeSendMessageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSendMessageRequestSerializer = {
  parse(json: any, path = "$"): CodeSendMessageRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent",
        "attachments",
        "command",
        "content",
        "effort",
        "handed_back",
        "model",
      ]),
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
                AttachmentRefSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      command:
        json["command"] != null
          ? decodeString(json["command"], path, "command")
          : json["command"],
      content:
        json["content"] != null
          ? decodeString(json["content"], path, "content")
          : undefined,
      effort:
        json["effort"] != null
          ? decodeString(json["effort"], path, "effort")
          : json["effort"],
      handedBack:
        json["handed_back"] != null
          ? decodeBoolean(json["handed_back"], path, "handed_back")
          : undefined,
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
    };
  },

  serialize(value: CodeSendMessageRequest): any {
    return {
      ...extraProperties(value, [
        "agent",
        "attachments",
        "command",
        "content",
        "effort",
        "handedBack",
        "model",
      ]),
      agent: value.agent,
      attachments:
        value.attachments != null
          ? value.attachments.map((item: any) => AttachmentRefSerializer.serialize(item))
          : undefined,
      command: value.command,
      content: value.content,
      effort: value.effort,
      handed_back: value.handedBack,
      model: value.model,
    };
  },
};
