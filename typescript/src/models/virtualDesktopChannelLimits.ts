// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * The channel limits of a virtual desktop session, as its
 * token carries them. The host may enforce lower ones (its own ceiling).
 */
export interface VirtualDesktopChannelLimits {
  /** Largest clipboard transfer, bytes. Present with a clipboard grant. */
  clipboardMaxBytes?: number | null | undefined;
  /** Allowed file extensions (lowercase, without the dot). Absent: any. */
  fileExtensions?: string[] | null | undefined;
  /**
   * Largest file of a file transfer, bytes. Present with a file grant. The
   * shared folder has no size or type limit.
   */
  fileMaxBytes?: number | null | undefined;
}

/** Converts `VirtualDesktopChannelLimits` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopChannelLimitsSerializer = {
  parse(json: any, path = "$"): VirtualDesktopChannelLimits {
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

  serialize(value: VirtualDesktopChannelLimits): any {
    return {
      ...extraProperties(value, ["clipboardMaxBytes", "fileExtensions", "fileMaxBytes"]),
      clipboard_max_bytes: value.clipboardMaxBytes,
      file_extensions: value.fileExtensions,
      file_max_bytes: value.fileMaxBytes,
    };
  },
};
