// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DesktopTransport, DesktopTransportSerializer } from "./desktopTransport.js";
import {
  type VirtualDesktopChannelLimits,
  VirtualDesktopChannelLimitsSerializer,
} from "./virtualDesktopChannelLimits.js";
import {
  type VirtualDesktopEndReason,
  VirtualDesktopEndReasonSerializer,
} from "./virtualDesktopEndReason.js";
import {
  type VirtualDesktopSessionPhase,
  VirtualDesktopSessionPhaseSerializer,
} from "./virtualDesktopSessionPhase.js";
/**
 * Audit payload for one step of a virtual desktop session. The
 * actor is the enclosing request's `oauth_id`, or the console job's identity
 * for the steps it observes.
 */
export interface VirtualDesktopSessionLog {
  /** The reason the caller gave. `break_glass` only. */
  breakGlassReason?: string | null | undefined;
  channelLimits?: VirtualDesktopChannelLimits | null | undefined;
  /** The client kind of a Bluewarp session (`web`). Absent on RDP. */
  client?: string | null | undefined;
  /** The clipboard channel was allowed for this session. */
  clipboard: boolean;
  /** Seconds the session ran. `ended` only. */
  durationSeconds?: number | null | undefined;
  endReason?: (VirtualDesktopEndReason | (string & {})) | null | undefined;
  /** The file-transfer channel was allowed for this session. */
  fileTransfer: boolean;
  /**
   * The session's grants: `view`, `control` and the channel grants (`clipboard_to_host`,
   * `file_from_host`, `audio_out`, `drive_to_host`…). Absent on older entries and on RDP.
   */
  grants?: string[] | undefined;
  /** The guest account the session logs in as. */
  guestUsername: string;
  /**
   * The host's own end reason, from its events (`client_closed`,
   * `lease_expired`, `hard_end`, `terminated`, `taken_over`,
   * `host_shutdown`). Bluewarp `ended` only.
   */
  hostReason?: string | null | undefined;
  phase: VirtualDesktopSessionPhase | (string & {});
  /** The session is recorded. Always `false` in v1: no recorder exists. */
  recording: boolean;
  /**
   * `<harbor slug>/<virtual machine id>`, the VM's HRN path, named
   * `resource_id` so the audit-log API's existing
   * `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
  /**
   * The refusal code that revoked the session (a mint refusal code, or
   * `DESTINATION_MISMATCH`, `UNTRACKED`, `OWNER_NOT_MEMBER`,
   * `GATEWAY_UNAVAILABLE`, `TRANSPORT_FORBIDDEN`, `IDENTITY_MISMATCH`).
   * `ended` with `revoked` only.
   */
  revokeCheck?: string | null | undefined;
  /**
   * The session id (the token's `jti`). Absent for `break_glass`, which is
   * not a desktop session.
   */
  sessionId?: string | null | undefined;
  transport?: (DesktopTransport | (string & {})) | null | undefined;
  virtualMachineId: string;
}

/** Converts `VirtualDesktopSessionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopSessionLogSerializer = {
  parse(json: any, path = "$"): VirtualDesktopSessionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "break_glass_reason",
        "channel_limits",
        "client",
        "clipboard",
        "duration_seconds",
        "end_reason",
        "file_transfer",
        "grants",
        "guest_username",
        "host_reason",
        "phase",
        "recording",
        "resource_id",
        "revoke_check",
        "session_id",
        "transport",
        "virtual_machine_id",
      ]),
      breakGlassReason:
        json["break_glass_reason"] != null
          ? decodeString(json["break_glass_reason"], path, "break_glass_reason")
          : json["break_glass_reason"],
      channelLimits:
        json["channel_limits"] != null
          ? VirtualDesktopChannelLimitsSerializer.parse(
              json["channel_limits"],
              decodePath(path, "channel_limits")
            )
          : json["channel_limits"],
      client:
        json["client"] != null
          ? decodeString(json["client"], path, "client")
          : json["client"],
      clipboard: decodeBoolean(json["clipboard"], path, "clipboard"),
      durationSeconds:
        json["duration_seconds"] != null
          ? decodeInteger(json["duration_seconds"], path, "duration_seconds")
          : json["duration_seconds"],
      endReason:
        json["end_reason"] != null
          ? VirtualDesktopEndReasonSerializer.parse(
              json["end_reason"],
              decodePath(path, "end_reason")
            )
          : json["end_reason"],
      fileTransfer: decodeBoolean(json["file_transfer"], path, "file_transfer"),
      grants:
        json["grants"] != null
          ? decodeList(
              json["grants"],
              path,
              "grants",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      guestUsername: decodeString(json["guest_username"], path, "guest_username"),
      hostReason:
        json["host_reason"] != null
          ? decodeString(json["host_reason"], path, "host_reason")
          : json["host_reason"],
      phase: VirtualDesktopSessionPhaseSerializer.parse(
        json["phase"],
        decodePath(path, "phase")
      ),
      recording: decodeBoolean(json["recording"], path, "recording"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      revokeCheck:
        json["revoke_check"] != null
          ? decodeString(json["revoke_check"], path, "revoke_check")
          : json["revoke_check"],
      sessionId:
        json["session_id"] != null
          ? decodeString(json["session_id"], path, "session_id")
          : json["session_id"],
      transport:
        json["transport"] != null
          ? DesktopTransportSerializer.parse(
              json["transport"],
              decodePath(path, "transport")
            )
          : json["transport"],
      virtualMachineId: decodeString(
        json["virtual_machine_id"],
        path,
        "virtual_machine_id"
      ),
    };
  },

  serialize(value: VirtualDesktopSessionLog): any {
    return {
      ...extraProperties(value, [
        "breakGlassReason",
        "channelLimits",
        "client",
        "clipboard",
        "durationSeconds",
        "endReason",
        "fileTransfer",
        "grants",
        "guestUsername",
        "hostReason",
        "phase",
        "recording",
        "resourceId",
        "revokeCheck",
        "sessionId",
        "transport",
        "virtualMachineId",
      ]),
      break_glass_reason: value.breakGlassReason,
      channel_limits:
        value.channelLimits != null
          ? VirtualDesktopChannelLimitsSerializer.serialize(value.channelLimits)
          : value.channelLimits,
      client: value.client,
      clipboard: value.clipboard,
      duration_seconds: value.durationSeconds,
      end_reason:
        value.endReason != null
          ? VirtualDesktopEndReasonSerializer.serialize(value.endReason)
          : value.endReason,
      file_transfer: value.fileTransfer,
      grants: value.grants,
      guest_username: value.guestUsername,
      host_reason: value.hostReason,
      phase: VirtualDesktopSessionPhaseSerializer.serialize(value.phase),
      recording: value.recording,
      resource_id: value.resourceId,
      revoke_check: value.revokeCheck,
      session_id: value.sessionId,
      transport:
        value.transport != null
          ? DesktopTransportSerializer.serialize(value.transport)
          : value.transport,
      virtual_machine_id: value.virtualMachineId,
    };
  },
};
