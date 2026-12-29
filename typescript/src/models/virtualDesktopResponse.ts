// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type VirtualDesktopTransportResponse,
  VirtualDesktopTransportResponseSerializer,
} from "./virtualDesktopTransportResponse.js";
/** One of the caller's desktops. */
export interface VirtualDesktopResponse {
  /**
   * The desktop was created asking for the clipboard. It does not say what a
   * session gets: see `clipboard_opted_out`.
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
   * whatever its organization allows.
   */
  fileTransferOptedOut?: boolean | undefined;
  guestUsername: string;
  harborId: string;
  name: string;
  /**
   * Why not: the reason of that condition, or on Bluewarp `HostStarting`,
   * `CodecLoading`, `CodecUnavailable`, `SessionStarting`, `SessionFailed`.
   */
  notReadyReason?: string | null | undefined;
  /** Sessions open now. */
  openSessions: number;
  /** The VM's phase, as the platform last reported it. */
  phase?: string | null | undefined;
  /**
   * Whether a Bluewarp session can be opened now: the
   * platform's readiness verdict, and a host that answers with its
   * encoder and the owner's session running.
   */
  ready: boolean;
  transport: VirtualDesktopTransportResponse;
  virtualMachineId: string;
}

/** Converts `VirtualDesktopResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopResponseSerializer = {
  parse(json: any, path = "$"): VirtualDesktopResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clipboard",
        "clipboard_opted_out",
        "file_transfer",
        "file_transfer_opted_out",
        "guest_username",
        "harbor_id",
        "name",
        "not_ready_reason",
        "open_sessions",
        "phase",
        "ready",
        "transport",
        "virtual_machine_id",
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
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      name: decodeString(json["name"], path, "name"),
      notReadyReason:
        json["not_ready_reason"] != null
          ? decodeString(json["not_ready_reason"], path, "not_ready_reason")
          : json["not_ready_reason"],
      openSessions: decodeInteger(json["open_sessions"], path, "open_sessions"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      ready: decodeBoolean(json["ready"], path, "ready"),
      transport: VirtualDesktopTransportResponseSerializer.parse(
        json["transport"],
        decodePath(path, "transport")
      ),
      virtualMachineId: decodeString(
        json["virtual_machine_id"],
        path,
        "virtual_machine_id"
      ),
    };
  },

  serialize(value: VirtualDesktopResponse): any {
    return {
      ...extraProperties(value, [
        "clipboard",
        "clipboardOptedOut",
        "fileTransfer",
        "fileTransferOptedOut",
        "guestUsername",
        "harborId",
        "name",
        "notReadyReason",
        "openSessions",
        "phase",
        "ready",
        "transport",
        "virtualMachineId",
      ]),
      clipboard: value.clipboard,
      clipboard_opted_out: value.clipboardOptedOut,
      file_transfer: value.fileTransfer,
      file_transfer_opted_out: value.fileTransferOptedOut,
      guest_username: value.guestUsername,
      harbor_id: value.harborId,
      name: value.name,
      not_ready_reason: value.notReadyReason,
      open_sessions: value.openSessions,
      phase: value.phase,
      ready: value.ready,
      transport: VirtualDesktopTransportResponseSerializer.serialize(value.transport),
      virtual_machine_id: value.virtualMachineId,
    };
  },
};
