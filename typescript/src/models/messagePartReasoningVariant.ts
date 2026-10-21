// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Model reasoning / thinking trace. */
export interface MessagePartReasoningVariant {
  /** opencode part id (`prt_...`); see `Text::id`. */
  id?: string | null | undefined;
  kind: "reasoning";
  text: string;
}

/** Converts `MessagePartReasoningVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartReasoningVariantSerializer = {
  parse(json: any, path = "$"): MessagePartReasoningVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind", "text"]),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "reasoning")
          : "reasoning",
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: MessagePartReasoningVariant): any {
    return {
      ...extraProperties(value, ["id", "kind", "text"]),
      id: value.id,
      kind: value.kind ?? "reasoning",
      text: value.text,
    };
  },
};
