// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A file attached to the turn — today the images a user pastes or drops
 * in the composer. The BYTES stay out of the message list: opencode stores
 * them as a `data:` URL on the part, and a thread with a few screenshots
 * would re-download megabytes on every refetch during a turn. When
 * `embedded` is true they are served by
 * `GET …/messages/{mid}/parts/{pid}/content` instead.
 */
export interface MessagePartFileVariant {
  /**
   * True when opencode holds the bytes with the message (`data:` URL) —
   * i.e. the part-content endpoint can serve them. False for parts that
   * only reference a path (`file://` @-mentions from other clients).
   */
  embedded: boolean;
  filename?: string | null | undefined;
  /** opencode part id (`prt_...`); also the `{pid}` of the content endpoint. */
  id?: string | null | undefined;
  kind: "file";
  /** MIME type as opencode recorded it (e.g. `image/png`). */
  mime: string;
  /**
   * Where the console wrote the file in the sandbox, for a file the
   * turn's model could not read natively. Its content is then served
   * from the sandbox while it runs.
   */
  path?: string | null | undefined;
  /** Decoded size in bytes, when the content is embedded. */
  size?: number | null | undefined;
}

/** Converts `MessagePartFileVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartFileVariantSerializer = {
  parse(json: any, path = "$"): MessagePartFileVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "embedded",
        "filename",
        "id",
        "kind",
        "mime",
        "path",
        "size",
      ]),
      embedded: decodeBoolean(json["embedded"], path, "embedded"),
      filename:
        json["filename"] != null
          ? decodeString(json["filename"], path, "filename")
          : json["filename"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "file")
          : "file",
      mime: decodeString(json["mime"], path, "mime"),
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      size:
        json["size"] != null ? decodeInteger(json["size"], path, "size") : json["size"],
    };
  },

  serialize(value: MessagePartFileVariant): any {
    return {
      ...extraProperties(value, [
        "embedded",
        "filename",
        "id",
        "kind",
        "mime",
        "path",
        "size",
      ]),
      embedded: value.embedded,
      filename: value.filename,
      id: value.id,
      kind: value.kind ?? "file",
      mime: value.mime,
      path: value.path,
      size: value.size,
    };
  },
};
