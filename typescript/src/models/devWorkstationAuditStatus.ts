// this file is @generated
import { extraProperties } from "../json.js";
import { type PreviewPosture, PreviewPostureSerializer } from "./previewPosture.js";
/**
 * What this workstation's user is told. Carries no transcript content: a
 * notice is not a read of the record.
 */
export interface DevWorkstationAuditStatus {
  /** Requests sent to the agent are recorded. */
  agentRequestsRecorded: boolean;
  previewPosture: PreviewPosture;
  /** Is anything at all being recorded on this workstation? */
  recording: boolean;
  /** Days a record is kept. `None` when nothing is being recorded. */
  retentionDays?: number | null | undefined;
  /** Command lines submitted in a terminal are recorded. */
  terminalCommandsRecorded: boolean;
}

/** Converts `DevWorkstationAuditStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationAuditStatusSerializer = {
  parse(json: any): DevWorkstationAuditStatus {
    return {
      ...extraProperties(json, [
        "agent_requests_recorded",
        "preview_posture",
        "recording",
        "retention_days",
        "terminal_commands_recorded",
      ]),
      agentRequestsRecorded: json["agent_requests_recorded"],
      previewPosture: PreviewPostureSerializer.parse(json["preview_posture"]),
      recording: json["recording"],
      retentionDays: json["retention_days"],
      terminalCommandsRecorded: json["terminal_commands_recorded"],
    };
  },

  serialize(value: DevWorkstationAuditStatus): any {
    return {
      ...extraProperties(value, [
        "agentRequestsRecorded",
        "previewPosture",
        "recording",
        "retentionDays",
        "terminalCommandsRecorded",
      ]),
      agent_requests_recorded: value.agentRequestsRecorded,
      preview_posture: PreviewPostureSerializer.serialize(value.previewPosture),
      recording: value.recording,
      retention_days: value.retentionDays,
      terminal_commands_recorded: value.terminalCommandsRecorded,
    };
  },
};
