// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * The limits of an organization's rule, as stored (`limits` JSONB). Each
 * absent member is Bluewarp's default (1 MiB, 100 MiB, any extension).
 */
export interface ChannelLimits {
  /** Largest clipboard transfer, bytes. */
  clipboardMaxBytes?: number | null | undefined;
  /**
   * Allowed file extensions, lowercase, without the dot (1 to 32 entries of
   * 1 to 8 characters of `[a-z0-9]`). Absent: any extension. File transfer
   * only: not applied to the shared folder.
   */
  fileExtensions?: string[] | null | undefined;
  /** Largest file of a file transfer, bytes. Not applied to the shared folder. */
  fileMaxBytes?: number | null | undefined;
}

/** Converts `ChannelLimits` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelLimitsSerializer = {
  parse(json: any, path = "$"): ChannelLimits {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clipboard_max_bytes",
        "file_extensions",
        "file_max_bytes",
      ]),
      clipboardMaxBytes:
        json["clipboard_max_bytes"] != null
          ? decodeInteger(json["clipboard_max_bytes"], path, "clipboard_max_bytes")
          : json["clipboard_max_bytes"],
      fileExtensions:
        json["file_extensions"] != null
          ? decodeList(
              json["file_extensions"],
              path,
              "file_extensions",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["file_extensions"],
      fileMaxBytes:
        json["file_max_bytes"] != null
          ? decodeInteger(json["file_max_bytes"], path, "file_max_bytes")
          : json["file_max_bytes"],
    };
  },

  serialize(value: ChannelLimits): any {
    return {
      ...extraProperties(value, ["clipboardMaxBytes", "fileExtensions", "fileMaxBytes"]),
      clipboard_max_bytes: value.clipboardMaxBytes,
      file_extensions: value.fileExtensions,
      file_max_bytes: value.fileMaxBytes,
    };
  },
};
