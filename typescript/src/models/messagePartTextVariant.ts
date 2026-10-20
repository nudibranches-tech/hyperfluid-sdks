// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): MessagePartTextVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind", "text"]),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "text")
          : "text",
      text: decodeString(json["text"], path, "text"),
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
