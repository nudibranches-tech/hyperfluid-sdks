// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";
/**
 * The body of `PATCH …/virtual-machines/{instance_id}/desktop/channels`: the
 * channels to turn off on this desktop, for good. `false` is the only value
 * a member takes; at least one member is needed.
 */
export interface OptOutOfDesktopChannelsBody {
  /** `false`: no clipboard on this desktop, whatever the organization allows. */
  clipboard?: boolean | undefined;
  /**
   * `false`: no file transfer and no shared folder on this desktop, whatever
   * the organization allows.
   */
  fileTransfer?: boolean | undefined;
}

/** Converts `OptOutOfDesktopChannelsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const OptOutOfDesktopChannelsBodySerializer = {
  parse(json: any, path = "$"): OptOutOfDesktopChannelsBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["clipboard", "file_transfer"]),
      clipboard:
        json["clipboard"] != null
          ? decodeBoolean(json["clipboard"], path, "clipboard")
          : undefined,
      fileTransfer:
        json["file_transfer"] != null
          ? decodeBoolean(json["file_transfer"], path, "file_transfer")
          : undefined,
    };
  },

  serialize(value: OptOutOfDesktopChannelsBody): any {
    return {
      ...extraProperties(value, ["clipboard", "fileTransfer"]),
      clipboard: value.clipboard,
      file_transfer: value.fileTransfer,
    };
  },
};
