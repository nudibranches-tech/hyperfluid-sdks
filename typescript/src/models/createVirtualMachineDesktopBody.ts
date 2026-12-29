// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";
/**
 * The channel opt-outs a desktop is created with. The
 * organization's channel rule decides what a session gets; a desktop can only
 * turn a channel off, for good.
 */
export interface CreateVirtualMachineDesktopBody {
  /**
   * `false` keeps the clipboard off on this desktop whatever the
   * organization allows. Absent (or `true`) follows the organization's
   * channel rule. `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while
   * the `virtual_desktops_clipboard` security rule is off.
   */
  clipboard?: boolean | null | undefined;
  /**
   * `false` keeps file transfer and the shared folder off on this desktop
   * whatever the organization allows. Absent (or `true`) follows the
   * organization's channel rule. `true` is refused with 422
   * `DESKTOP_POLICY_FORBIDS` while the `virtual_desktops_file_transfer`
   * security rule is off.
   */
  fileTransfer?: boolean | null | undefined;
}

/** Converts `CreateVirtualMachineDesktopBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateVirtualMachineDesktopBodySerializer = {
  parse(json: any, path = "$"): CreateVirtualMachineDesktopBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["clipboard", "file_transfer"]),
      clipboard:
        json["clipboard"] != null
          ? decodeBoolean(json["clipboard"], path, "clipboard")
          : json["clipboard"],
      fileTransfer:
        json["file_transfer"] != null
          ? decodeBoolean(json["file_transfer"], path, "file_transfer")
          : json["file_transfer"],
    };
  },

  serialize(value: CreateVirtualMachineDesktopBody): any {
    return {
      ...extraProperties(value, ["clipboard", "fileTransfer"]),
      clipboard: value.clipboard,
      file_transfer: value.fileTransfer,
    };
  },
};
