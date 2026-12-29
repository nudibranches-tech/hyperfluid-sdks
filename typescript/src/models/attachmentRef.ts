// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A file already in the sandbox, as a prompt refers to it, as the upload
 * answers with it and as a message's metadata records it. Never its bytes.
 */
export interface AttachmentRef {
  /** MIME type, normalized (lower case, no parameters). */
  mime: string;
  /** File name in the upload's directory. */
  name: string;
  /** Absolute path in the sandbox: `/workspace/.attachments/<upload id>/<name>`. */
  path: string;
  /** Size in bytes. */
  size: number;
}

/** Converts `AttachmentRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const AttachmentRefSerializer = {
  parse(json: any, path = "$"): AttachmentRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mime", "name", "path", "size"]),
      mime: decodeString(json["mime"], path, "mime"),
      name: decodeString(json["name"], path, "name"),
      path: decodeString(json["path"], path, "path"),
      size: decodeInteger(json["size"], path, "size"),
    };
  },

  serialize(value: AttachmentRef): any {
    return {
      ...extraProperties(value, ["mime", "name", "path", "size"]),
      mime: value.mime,
      name: value.name,
      path: value.path,
      size: value.size,
    };
  },
};
