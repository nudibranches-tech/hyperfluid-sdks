// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CodeUnreadable, CodeUnreadableSerializer } from "./codeUnreadable.js";
/** One file of a product at a commit. */
export interface CodeFile {
  blobSha: string;
  /** Absent when `unreadable` says why. */
  content?: string | null | undefined;
  path: string;
  rev: string;
  size: number;
  unreadable?: (CodeUnreadable | (string & {})) | null | undefined;
}

/** Converts `CodeFile` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeFileSerializer = {
  parse(json: any, path = "$"): CodeFile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "blob_sha",
        "content",
        "path",
        "rev",
        "size",
        "unreadable",
      ]),
      blobSha: decodeString(json["blob_sha"], path, "blob_sha"),
      content:
        json["content"] != null
          ? decodeString(json["content"], path, "content")
          : json["content"],
      path: decodeString(json["path"], path, "path"),
      rev: decodeString(json["rev"], path, "rev"),
      size: decodeInteger(json["size"], path, "size"),
      unreadable:
        json["unreadable"] != null
          ? CodeUnreadableSerializer.parse(
              json["unreadable"],
              decodePath(path, "unreadable")
            )
          : json["unreadable"],
    };
  },

  serialize(value: CodeFile): any {
    return {
      ...extraProperties(value, [
        "blobSha",
        "content",
        "path",
        "rev",
        "size",
        "unreadable",
      ]),
      blob_sha: value.blobSha,
      content: value.content,
      path: value.path,
      rev: value.rev,
      size: value.size,
      unreadable:
        value.unreadable != null
          ? CodeUnreadableSerializer.serialize(value.unreadable)
          : value.unreadable,
    };
  },
};
