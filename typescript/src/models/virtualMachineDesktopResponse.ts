// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** The desktop block of a virtual machine response (ADR-0078). */
export interface VirtualMachineDesktopResponse {
  clipboard: boolean;
  fileTransfer: boolean;
  /** The guest account the owner logs into. */
  guestUsername: string;
  /**
   * That condition's reason while it is not `True`; absent when ready or
   * when the operator has not reported the condition yet.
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
        "file_transfer",
        "guest_username",
        "not_ready_reason",
        "owner_is_member",
        "owner_user_id",
        "ready",
      ]),
      clipboard: decodeBoolean(json["clipboard"], path, "clipboard"),
      fileTransfer: decodeBoolean(json["file_transfer"], path, "file_transfer"),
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
        "fileTransfer",
        "guestUsername",
        "notReadyReason",
        "ownerIsMember",
        "ownerUserId",
        "ready",
      ]),
      clipboard: value.clipboard,
      file_transfer: value.fileTransfer,
      guest_username: value.guestUsername,
      not_ready_reason: value.notReadyReason,
      owner_is_member: value.ownerIsMember,
      owner_user_id: value.ownerUserId,
      ready: value.ready,
    };
  },
};
