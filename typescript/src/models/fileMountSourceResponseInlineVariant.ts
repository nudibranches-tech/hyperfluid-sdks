// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): FileMountSourceResponseInlineVariant {
    return {
      ...extraProperties(json, ["content", "type"]),
      content: json["content"],
      type: json["type"] ?? "Inline",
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
