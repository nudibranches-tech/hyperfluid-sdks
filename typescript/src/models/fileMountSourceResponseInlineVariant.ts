// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Content is stored inline in the spec. */
export interface FileMountSourceResponseInlineVariant {
  /**
   * Literal file content. Empty string is valid (e.g. an intentionally
   * empty config file).
   */
  content: string;
  type: "Inline";
}

/** Converts `FileMountSourceResponseInlineVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileMountSourceResponseInlineVariantSerializer = {
  parse(json: any, path = "$"): FileMountSourceResponseInlineVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "type"]),
      content: decodeString(json["content"], path, "content"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "Inline")
          : "Inline",
    };
  },

  serialize(value: FileMountSourceResponseInlineVariant): any {
    return {
      ...extraProperties(value, ["content", "type"]),
      content: value.content,
      type: value.type ?? "Inline",
    };
  },
};
