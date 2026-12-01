// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CodeFileContent {
  /** The text, or base64 for a binary file. */
  content: string;
  /** `text`, `binary`, or `too_large` (over 4 MiB: no content). */
  kind: string;
  mimeType?: string | null | undefined;
  path: string;
}

/** Converts `CodeFileContent` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeFileContentSerializer = {
  parse(json: any, path = "$"): CodeFileContent {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "kind", "mime_type", "path"]),
      content: decodeString(json["content"], path, "content"),
      kind: decodeString(json["kind"], path, "kind"),
      mimeType:
        json["mime_type"] != null
          ? decodeString(json["mime_type"], path, "mime_type")
          : json["mime_type"],
      path: decodeString(json["path"], path, "path"),
    };
  },

  serialize(value: CodeFileContent): any {
    return {
      ...extraProperties(value, ["content", "kind", "mimeType", "path"]),
      content: value.content,
      kind: value.kind,
      mime_type: value.mimeType,
      path: value.path,
    };
  },
};
