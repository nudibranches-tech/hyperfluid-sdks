// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An attachment of a queued message: its type and name, never its bytes. */
export interface CodeQueuedAttachment {
  filename?: string | null | undefined;
  mime: string;
}

/** Converts `CodeQueuedAttachment` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeQueuedAttachmentSerializer = {
  parse(json: any, path = "$"): CodeQueuedAttachment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["filename", "mime"]),
      filename:
        json["filename"] != null
          ? decodeString(json["filename"], path, "filename")
          : json["filename"],
      mime: decodeString(json["mime"], path, "mime"),
    };
  },

  serialize(value: CodeQueuedAttachment): any {
    return {
      ...extraProperties(value, ["filename", "mime"]),
      filename: value.filename,
      mime: value.mime,
    };
  },
};
