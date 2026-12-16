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
  clipboard: boolean;
  fileTransfer: boolean;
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
  /** The VM's phase, as the operator last reported it. */
  phase?: string | null | undefined;
  /**
   * Whether a session can be opened now, on the transport the desktop
   * runs: `DesktopReady` on RDP; on Bluewarp, `BluewarpReady` and a host
   * that answers with its encoder and the owner's session running.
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
        "file_transfer",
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
      fileTransfer: decodeBoolean(json["file_transfer"], path, "file_transfer"),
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
        "fileTransfer",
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
      file_transfer: value.fileTransfer,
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
