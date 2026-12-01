// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";
/**
 * The channels a desktop is created with. Both are off unless the
 * organization's matching security rule allows them and the caller asks.
 */
export interface CreateVirtualMachineDesktopBody {
  /**
   * Clipboard redirection between the browser and the desktop. Absent is
   * off. `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while the
   * `virtual_desktops_clipboard` rule is off.
   */
  clipboard?: boolean | null | undefined;
  /**
   * File transfer between the browser and the desktop. Absent is off.
   * `true` is refused with 422 `DESKTOP_POLICY_FORBIDS` while the
   * `virtual_desktops_file_transfer` rule is off.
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
