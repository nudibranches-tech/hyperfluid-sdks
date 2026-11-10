// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ConsoleSessionPhase,
  ConsoleSessionPhaseSerializer,
} from "./consoleSessionPhase.js";
/**
 * Audit payload for a browser console session on a virtual machine. The
 * actor is the enclosing request's `oauth_id`.
 *
 * The console carries keyboard-and-screen control of the guest, so the ledger
 * records who attached to which VM and for how long; the bytes relayed are
 * never captured.
 */
export interface VirtualMachineConsoleSessionLog {
  /** `graphical` or `serial`. */
  consoleKind: string;
  /** Seconds the session stayed open. Absent on `opened`. */
  durationSeconds?: number | null | undefined;
  /**
   * Why a `closed` session ended: `browser`, `guest`, `token_expired`,
   * `access_revoked` or `error`. Absent on `opened`.
   */
  endReason?: string | null | undefined;
  phase: ConsoleSessionPhase | (string & {});
  /**
   * `<harbor_slug>/<virtual_machine_id>`, the VM's HRN path, named
   * `resource_id` so the audit-log API's existing
   * `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
  virtualMachineId: string;
}

/** Converts `VirtualMachineConsoleSessionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineConsoleSessionLogSerializer = {
  parse(json: any, path = "$"): VirtualMachineConsoleSessionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "console_kind",
        "duration_seconds",
        "end_reason",
        "phase",
        "resource_id",
        "virtual_machine_id",
      ]),
      consoleKind: decodeString(json["console_kind"], path, "console_kind"),
      durationSeconds:
        json["duration_seconds"] != null
          ? decodeInteger(json["duration_seconds"], path, "duration_seconds")
          : json["duration_seconds"],
      endReason:
        json["end_reason"] != null
          ? decodeString(json["end_reason"], path, "end_reason")
          : json["end_reason"],
      phase: ConsoleSessionPhaseSerializer.parse(
        json["phase"],
        decodePath(path, "phase")
      ),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      virtualMachineId: decodeString(
        json["virtual_machine_id"],
        path,
        "virtual_machine_id"
      ),
    };
  },

  serialize(value: VirtualMachineConsoleSessionLog): any {
    return {
      ...extraProperties(value, [
        "consoleKind",
        "durationSeconds",
        "endReason",
        "phase",
        "resourceId",
        "virtualMachineId",
      ]),
      console_kind: value.consoleKind,
      duration_seconds: value.durationSeconds,
      end_reason: value.endReason,
      phase: ConsoleSessionPhaseSerializer.serialize(value.phase),
      resource_id: value.resourceId,
      virtual_machine_id: value.virtualMachineId,
    };
  },
};
