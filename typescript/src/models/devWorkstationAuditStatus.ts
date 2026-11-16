// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type PreviewPosture, PreviewPostureSerializer } from "./previewPosture.js";
/**
 * What this workstation's user is told. Carries no transcript content: a
 * notice is not a read of the record.
 */
export interface DevWorkstationAuditStatus {
  /** Requests sent to the agent are recorded. */
  agentRequestsRecorded: boolean;
  /**
   * The IDE's file operations (read, write, upload, download, move, delete,
   * search) are recorded as metadata: who touched which path, how many
   * bytes, never the content.
   */
  fileAccessRecorded: boolean;
  previewPosture: PreviewPosture | (string & {});
  /** Is anything at all being recorded on this workstation? */
  recording: boolean;
  /** Days a record is kept. `None` when nothing is being recorded. */
  retentionDays?: number | null | undefined;
  /** Command lines submitted in a terminal are recorded. */
  terminalCommandsRecorded: boolean;
}

/** Converts `DevWorkstationAuditStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationAuditStatusSerializer = {
  parse(json: any, path = "$"): DevWorkstationAuditStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent_requests_recorded",
        "file_access_recorded",
        "preview_posture",
        "recording",
        "retention_days",
        "terminal_commands_recorded",
      ]),
      agentRequestsRecorded: decodeBoolean(
        json["agent_requests_recorded"],
        path,
        "agent_requests_recorded"
      ),
      fileAccessRecorded: decodeBoolean(
        json["file_access_recorded"],
        path,
        "file_access_recorded"
      ),
      previewPosture: PreviewPostureSerializer.parse(
        json["preview_posture"],
        decodePath(path, "preview_posture")
      ),
      recording: decodeBoolean(json["recording"], path, "recording"),
      retentionDays:
        json["retention_days"] != null
          ? decodeInteger(json["retention_days"], path, "retention_days")
          : json["retention_days"],
      terminalCommandsRecorded: decodeBoolean(
        json["terminal_commands_recorded"],
        path,
        "terminal_commands_recorded"
      ),
    };
  },

  serialize(value: DevWorkstationAuditStatus): any {
    return {
      ...extraProperties(value, [
        "agentRequestsRecorded",
        "fileAccessRecorded",
        "previewPosture",
        "recording",
        "retentionDays",
        "terminalCommandsRecorded",
      ]),
      agent_requests_recorded: value.agentRequestsRecorded,
      file_access_recorded: value.fileAccessRecorded,
      preview_posture: PreviewPostureSerializer.serialize(value.previewPosture),
      recording: value.recording,
      retention_days: value.retentionDays,
      terminal_commands_recorded: value.terminalCommandsRecorded,
    };
  },
};
