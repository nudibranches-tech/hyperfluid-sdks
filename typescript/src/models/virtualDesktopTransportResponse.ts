// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type BluewarpHostState,
  BluewarpHostStateSerializer,
} from "./bluewarpHostState.js";
import { type DesktopTransport, DesktopTransportSerializer } from "./desktopTransport.js";
/** The transport of a desktop. */
export interface VirtualDesktopTransportResponse {
  /**
   * The operator's `DesktopReady` is `True`: a Bluewarp session can reach
   * the desktop.
   */
  bluewarpReady: boolean;
  effective?: (DesktopTransport | (string & {})) | null | undefined;
  hostState?: BluewarpHostState | null | undefined;
  /** Its reason while it is not. */
  notReadyReason?: string | null | undefined;
  /**
   * The running desktop started on RDP: nothing reaches it until it is
   * restarted, which brings it up on Bluewarp with its disk.
   */
  restartRequired: boolean;
}

/** Converts `VirtualDesktopTransportResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopTransportResponseSerializer = {
  parse(json: any, path = "$"): VirtualDesktopTransportResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bluewarp_ready",
        "effective",
        "host_state",
        "not_ready_reason",
        "restart_required",
      ]),
      bluewarpReady: decodeBoolean(json["bluewarp_ready"], path, "bluewarp_ready"),
      effective:
        json["effective"] != null
          ? DesktopTransportSerializer.parse(
              json["effective"],
              decodePath(path, "effective")
            )
          : json["effective"],
      hostState:
        json["host_state"] != null
          ? BluewarpHostStateSerializer.parse(
              json["host_state"],
              decodePath(path, "host_state")
            )
          : json["host_state"],
      notReadyReason:
        json["not_ready_reason"] != null
          ? decodeString(json["not_ready_reason"], path, "not_ready_reason")
          : json["not_ready_reason"],
      restartRequired: decodeBoolean(json["restart_required"], path, "restart_required"),
    };
  },

  serialize(value: VirtualDesktopTransportResponse): any {
    return {
      ...extraProperties(value, [
        "bluewarpReady",
        "effective",
        "hostState",
        "notReadyReason",
        "restartRequired",
      ]),
      bluewarp_ready: value.bluewarpReady,
      effective:
        value.effective != null
          ? DesktopTransportSerializer.serialize(value.effective)
          : value.effective,
      host_state:
        value.hostState != null
          ? BluewarpHostStateSerializer.serialize(value.hostState)
          : value.hostState,
      not_ready_reason: value.notReadyReason,
      restart_required: value.restartRequired,
    };
  },
};
