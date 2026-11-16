// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WorkstationFileAccessLog,
  WorkstationFileAccessLogSerializer,
} from "./workstationFileAccessLog.js";
/**
 * An IDE file operation on a dev workstation (read, write, upload,
 * download, move, delete, search), recorded as metadata only because the
 * organization is in workstation audit mode (ADR-0058 D0.4, D10.6). Same
 * audience and same exclusion as [`Self::WorkstationAgentRequest`]: owner
 * transcript only, never a tenant `audit_log:read` listing.
 */
export interface AuditLogEventWorkstationFileAccessVariant {
  data: WorkstationFileAccessLog;
  type: "workstation_file_access";
}

/** Converts `AuditLogEventWorkstationFileAccessVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventWorkstationFileAccessVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventWorkstationFileAccessVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: WorkstationFileAccessLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "workstation_file_access")
          : "workstation_file_access",
    };
  },

  serialize(value: AuditLogEventWorkstationFileAccessVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: WorkstationFileAccessLogSerializer.serialize(value.data),
      type: value.type ?? "workstation_file_access",
    };
  },
};
