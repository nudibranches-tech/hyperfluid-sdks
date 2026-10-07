// this file is @generated
import { extraProperties } from "../json.js";
/** Model reasoning / thinking trace. */
export interface MessagePartReasoningVariant {
  /** opencode part id (`prt_...`); see `Text::id`. */
  id?: string | null | undefined;
  kind: "reasoning";
  text: string;
}

/** Converts `MessagePartReasoningVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartReasoningVariantSerializer = {
  parse(json: any): MessagePartReasoningVariant {
    return {
      ...extraProperties(json, ["id", "kind", "text"]),
      id: json["id"],
      kind: json["kind"] ?? "reasoning",
      text: json["text"],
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
