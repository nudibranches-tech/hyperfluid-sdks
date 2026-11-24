// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VolumeBackupActionLog,
  VolumeBackupActionLogSerializer,
} from "./volumeBackupActionLog.js";
/**
 * A principal released a restore's hold on a volume ("start with an empty volume") or
 * deleted an app or workstation without its final restore point (ADR-0063 D9, D11).
 */
export interface AuditLogEventVolumeBackupActionVariant {
  data: VolumeBackupActionLog;
  type: "volume_backup_action";
}

/** Converts `AuditLogEventVolumeBackupActionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVolumeBackupActionVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVolumeBackupActionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VolumeBackupActionLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "volume_backup_action")
          : "volume_backup_action",
    };
  },

  serialize(value: AuditLogEventVolumeBackupActionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VolumeBackupActionLogSerializer.serialize(value.data),
      type: value.type ?? "volume_backup_action",
    };
  },
};
