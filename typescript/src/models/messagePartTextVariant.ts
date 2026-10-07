// this file is @generated
import { extraProperties } from "../json.js";
/** Prose (markdown). */
export interface MessagePartTextVariant {
  /**
   * opencode part id (`prt_...`). Optional for back-compat: rows from an
   * older BFF omit it and the reducer falls back to append-only ordering.
   */
  id?: string | null | undefined;
  kind: "text";
  text: string;
}

/** Converts `MessagePartTextVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartTextVariantSerializer = {
  parse(json: any): MessagePartTextVariant {
    return {
      ...extraProperties(json, ["id", "kind", "text"]),
      id: json["id"],
      kind: json["kind"] ?? "text",
      text: json["text"],
    };
  },

  serialize(value: MessagePartTextVariant): any {
    return {
      ...extraProperties(value, ["id", "kind", "text"]),
      id: value.id,
      kind: value.kind ?? "text",
      text: value.text,
    };
  },
};
