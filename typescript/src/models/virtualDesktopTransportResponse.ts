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
  bluewarpAllowed: boolean;
  /**
   * The install has a usable Bluewarp configuration (whatever the
   * organization's rule says): the page offers the transport setting only
   * then (on an install without Bluewarp every desktop runs RDP and the
   * transport `PUT` answers `DESKTOP_BLUEWARP_UNAVAILABLE`).
   */
  bluewarpAvailable: boolean;
  /** The operator's `BluewarpReady` condition is `True`. */
  bluewarpReady: boolean;
  configured?: (DesktopTransport | (string & {})) | null | undefined;
  default: DesktopTransport | (string & {});
  effective?: (DesktopTransport | (string & {})) | null | undefined;
  hostState?: BluewarpHostState | null | undefined;
  /** Its reason while it is not. */
  notReadyReason?: string | null | undefined;
  pending?: (DesktopTransport | (string & {})) | null | undefined;
  rdpAllowed: boolean;
  /** Why (`Override`, `Default`, `NotAllowed`, `BluewarpNotConfigured`). */
  reason?: string | null | undefined;
}

/** Converts `VirtualDesktopTransportResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopTransportResponseSerializer = {
  parse(json: any, path = "$"): VirtualDesktopTransportResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bluewarp_allowed",
        "bluewarp_available",
        "bluewarp_ready",
        "configured",
        "default",
        "effective",
        "host_state",
        "not_ready_reason",
        "pending",
        "rdp_allowed",
        "reason",
      ]),
      bluewarpAllowed: decodeBoolean(json["bluewarp_allowed"], path, "bluewarp_allowed"),
      bluewarpAvailable: decodeBoolean(
        json["bluewarp_available"],
        path,
        "bluewarp_available"
      ),
      bluewarpReady: decodeBoolean(json["bluewarp_ready"], path, "bluewarp_ready"),
      configured:
        json["configured"] != null
          ? DesktopTransportSerializer.parse(
              json["configured"],
              decodePath(path, "configured")
            )
          : json["configured"],
      default: DesktopTransportSerializer.parse(
        json["default"],
        decodePath(path, "default")
      ),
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
      pending:
        json["pending"] != null
          ? DesktopTransportSerializer.parse(json["pending"], decodePath(path, "pending"))
          : json["pending"],
      rdpAllowed: decodeBoolean(json["rdp_allowed"], path, "rdp_allowed"),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
    };
  },

  serialize(value: VirtualDesktopTransportResponse): any {
    return {
      ...extraProperties(value, [
        "bluewarpAllowed",
        "bluewarpAvailable",
        "bluewarpReady",
        "configured",
        "default",
        "effective",
        "hostState",
        "notReadyReason",
        "pending",
        "rdpAllowed",
        "reason",
      ]),
      bluewarp_allowed: value.bluewarpAllowed,
      bluewarp_available: value.bluewarpAvailable,
      bluewarp_ready: value.bluewarpReady,
      configured:
        value.configured != null
          ? DesktopTransportSerializer.serialize(value.configured)
          : value.configured,
      default: DesktopTransportSerializer.serialize(value.default),
      effective:
        value.effective != null
          ? DesktopTransportSerializer.serialize(value.effective)
          : value.effective,
      host_state:
        value.hostState != null
          ? BluewarpHostStateSerializer.serialize(value.hostState)
          : value.hostState,
      not_ready_reason: value.notReadyReason,
      pending:
        value.pending != null
          ? DesktopTransportSerializer.serialize(value.pending)
          : value.pending,
      rdp_allowed: value.rdpAllowed,
      reason: value.reason,
    };
  },
};
