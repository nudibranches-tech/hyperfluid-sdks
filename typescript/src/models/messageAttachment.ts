// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One image attached to a user turn. The BFF re-encodes it as the `data:`
 * URL `file` part opencode expects — verified on opencode 1.18.18: a
 * `{ type: "file", mime, filename, url: "data:<mime>;base64,…" }` part is
 * accepted on `/session/{id}/message`, stored verbatim in the message list,
 * and handed to the model as an image.
 */
export interface MessageAttachment {
  /** Raw bytes, standard base64 (NO `data:` prefix). Decoded size ≤ 5 MiB. */
  data: string;
  /** Original file name, shown in the transcript. Sanitized before forwarding. */
  filename?: string | null | undefined;
  /**
   * Image MIME type; one of `image/png`, `image/jpeg`, `image/gif`,
   * `image/webp`.
   */
  mime: string;
}

/** Converts `MessageAttachment` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessageAttachmentSerializer = {
  parse(json: any, path = "$"): MessageAttachment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "filename", "mime"]),
      data: decodeString(json["data"], path, "data"),
      filename:
        json["filename"] != null
          ? decodeString(json["filename"], path, "filename")
          : json["filename"],
      mime: decodeString(json["mime"], path, "mime"),
    };
  },

  serialize(value: MessageAttachment): any {
    return {
      ...extraProperties(value, ["data", "filename", "mime"]),
      data: value.data,
      filename: value.filename,
      mime: value.mime,
    };
  },
};
