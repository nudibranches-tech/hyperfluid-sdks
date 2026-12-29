// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** The desktop block of a virtual machine response. */
export interface VirtualMachineDesktopResponse {
  /**
   * The desktop was created asking for the clipboard. It does not say what a
   * session gets: the organization's channel rule decides, and
   * `clipboard_opted_out` turns it off on this desktop.
   */
  clipboard: boolean;
  /**
   * The clipboard is off on this desktop for good, whatever its
   * organization allows. `false`: the desktop follows its
   * organization's channel rule.
   */
  clipboardOptedOut?: boolean | undefined;
  /** The same for file transfer; see `file_transfer_opted_out`. */
  fileTransfer: boolean;
  /**
   * File transfer and the shared folder are off on this desktop for good,
   * whatever its organization allows. `false`: the desktop
   * follows its organization's channel rule.
   */
  fileTransferOptedOut?: boolean | undefined;
  /** The guest account the owner logs into. */
  guestUsername: string;
  /**
   * That condition's reason while it is not `True`; absent when ready or
   * when the platform has not reported the condition yet.
   */
  notReadyReason?: string | null | undefined;
  /**
   * Whether the owner is still a member of the organization. A desktop whose
   * owner left is stopped and its password rotated; nobody inherits it.
   */
  ownerIsMember: boolean;
  /** The owner's OIDC `sub`: the only identity a session can be opened for. */
  ownerUserId: string;
  /**
   * Whether a session can be opened: the readiness condition of the
   * transport the desktop runs on is `True` (`BluewarpReady` on a desktop
   * whose effective transport is Bluewarp, `DesktopReady` otherwise).
   */
  ready: boolean;
}

/** Converts `VirtualMachineDesktopResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineDesktopResponseSerializer = {
  parse(json: any, path = "$"): VirtualMachineDesktopResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clipboard",
        "clipboard_opted_out",
        "file_transfer",
        "file_transfer_opted_out",
        "guest_username",
        "not_ready_reason",
        "owner_is_member",
        "owner_user_id",
        "ready",
      ]),
      clipboard: decodeBoolean(json["clipboard"], path, "clipboard"),
      clipboardOptedOut:
        json["clipboard_opted_out"] != null
          ? decodeBoolean(json["clipboard_opted_out"], path, "clipboard_opted_out")
          : undefined,
      fileTransfer: decodeBoolean(json["file_transfer"], path, "file_transfer"),
      fileTransferOptedOut:
        json["file_transfer_opted_out"] != null
          ? decodeBoolean(
              json["file_transfer_opted_out"],
              path,
              "file_transfer_opted_out"
            )
          : undefined,
      guestUsername: decodeString(json["guest_username"], path, "guest_username"),
      notReadyReason:
        json["not_ready_reason"] != null
          ? decodeString(json["not_ready_reason"], path, "not_ready_reason")
          : json["not_ready_reason"],
      ownerIsMember: decodeBoolean(json["owner_is_member"], path, "owner_is_member"),
      ownerUserId: decodeString(json["owner_user_id"], path, "owner_user_id"),
      ready: decodeBoolean(json["ready"], path, "ready"),
    };
  },

  serialize(value: VirtualMachineDesktopResponse): any {
    return {
      ...extraProperties(value, [
        "clipboard",
        "clipboardOptedOut",
        "fileTransfer",
        "fileTransferOptedOut",
        "guestUsername",
        "notReadyReason",
        "ownerIsMember",
        "ownerUserId",
        "ready",
      ]),
      clipboard: value.clipboard,
      clipboard_opted_out: value.clipboardOptedOut,
      file_transfer: value.fileTransfer,
      file_transfer_opted_out: value.fileTransferOptedOut,
      guest_username: value.guestUsername,
      not_ready_reason: value.notReadyReason,
      owner_is_member: value.ownerIsMember,
      owner_user_id: value.ownerUserId,
      ready: value.ready,
    };
  },
};
