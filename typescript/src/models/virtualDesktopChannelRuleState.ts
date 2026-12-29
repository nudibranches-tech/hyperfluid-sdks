// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/** One side of a change of an organization's channel rule: the rights (grant names) and the limits it allows. */
export interface VirtualDesktopChannelRuleState {
  /** Largest clipboard transfer, bytes; absent = Bluewarp's default (1 MiB). */
  clipboardMaxBytes?: number | null | undefined;
  /** Allowed file extensions; absent = any. */
  fileExtensions?: string[] | null | undefined;
  /** Largest file, bytes; absent = Bluewarp's default (100 MiB). */
  fileMaxBytes?: number | null | undefined;
  /**
   * Grant names the organization allows (`clipboard_to_host`,
   * `file_from_host`, `audio_out`, `drive_to_host`…).
   */
  rights: string[];
}

/** Converts `VirtualDesktopChannelRuleState` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopChannelRuleStateSerializer = {
  parse(json: any, path = "$"): VirtualDesktopChannelRuleState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clipboard_max_bytes",
        "file_extensions",
        "file_max_bytes",
        "rights",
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
      rights: decodeList(
        json["rights"],
        path,
        "rights",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: VirtualDesktopChannelRuleState): any {
    return {
      ...extraProperties(value, [
        "clipboardMaxBytes",
        "fileExtensions",
        "fileMaxBytes",
        "rights",
      ]),
      clipboard_max_bytes: value.clipboardMaxBytes,
      file_extensions: value.fileExtensions,
      file_max_bytes: value.fileMaxBytes,
      rights: value.rights,
    };
  },
};
