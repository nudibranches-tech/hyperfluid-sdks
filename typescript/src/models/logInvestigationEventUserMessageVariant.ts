// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type UserMessageKind, UserMessageKindSerializer } from "./userMessageKind.js";

export interface LogInvestigationEventUserMessageVariant {
  kind: "user_message";
  messageKind: UserMessageKind | (string & {});
  /** Masked, as the model sees it. */
  text: string;
  turn: number;
}

/** Converts `LogInvestigationEventUserMessageVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationEventUserMessageVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationEventUserMessageVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "message_kind", "text", "turn"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "user_message")
          : "user_message",
      messageKind: UserMessageKindSerializer.parse(
        json["message_kind"],
        decodePath(path, "message_kind")
      ),
      text: decodeString(json["text"], path, "text"),
      turn: decodeInteger(json["turn"], path, "turn"),
    };
  },

  serialize(value: LogInvestigationEventUserMessageVariant): any {
    return {
      ...extraProperties(value, ["kind", "messageKind", "text", "turn"]),
      kind: value.kind ?? "user_message",
      message_kind: UserMessageKindSerializer.serialize(value.messageKind),
      text: value.text,
      turn: value.turn,
    };
  },
};
