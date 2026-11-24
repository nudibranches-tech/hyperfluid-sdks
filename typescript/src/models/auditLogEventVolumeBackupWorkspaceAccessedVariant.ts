// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VolumeBackupWorkspaceAccessedLog,
  VolumeBackupWorkspaceAccessedLogSerializer,
} from "./volumeBackupWorkspaceAccessedLog.js";
/**
 * A principal reached the restore points of another user's workstation through
 * `volume_backup:manage_workspaces` (ADR-0063 D11). Recorded on every such use.
 */
export interface AuditLogEventVolumeBackupWorkspaceAccessedVariant {
  data: VolumeBackupWorkspaceAccessedLog;
  type: "volume_backup_workspace_accessed";
}

/** Converts `AuditLogEventVolumeBackupWorkspaceAccessedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVolumeBackupWorkspaceAccessedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVolumeBackupWorkspaceAccessedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VolumeBackupWorkspaceAccessedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "volume_backup_workspace_accessed")
          : "volume_backup_workspace_accessed",
    };
  },

  serialize(value: AuditLogEventVolumeBackupWorkspaceAccessedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VolumeBackupWorkspaceAccessedLogSerializer.serialize(value.data),
      type: value.type ?? "volume_backup_workspace_accessed",
    };
  },
};
