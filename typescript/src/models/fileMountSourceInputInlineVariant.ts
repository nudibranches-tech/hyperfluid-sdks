// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Literal bytes stored inline in the spec. Per-file cap 8 KiB; total
 * cap across all file mounts on the app is 32 KiB.
 */
export interface FileMountSourceInputInlineVariant {
  content: string;
  type: "Inline";
}

/** Converts `FileMountSourceInputInlineVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileMountSourceInputInlineVariantSerializer = {
  parse(json: any, path = "$"): FileMountSourceInputInlineVariant {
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

  serialize(value: FileMountSourceInputInlineVariant): any {
    return {
      ...extraProperties(value, ["content", "type"]),
      content: value.content,
      type: value.type ?? "Inline",
    };
  },
};
