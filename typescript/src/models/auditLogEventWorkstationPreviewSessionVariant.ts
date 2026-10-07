// this file is @generated
import { extraProperties } from "../json.js";
import {
  type WorkstationPreviewSessionLog,
  WorkstationPreviewSessionLogSerializer,
} from "./workstationPreviewSessionLog.js";
/**
 * A preview session was opened into a workstation while the organization
 * was in audit mode with `PreviewPosture::Record`. Records that an
 * unrecorded interactive channel was available, and for how long, which
 * is the fact a reviewer needs even without its contents.
 */
export interface AuditLogEventWorkstationPreviewSessionVariant {
  data: WorkstationPreviewSessionLog;
  type: "workstation_preview_session";
}

/** Converts `AuditLogEventWorkstationPreviewSessionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventWorkstationPreviewSessionVariantSerializer = {
  parse(json: any): AuditLogEventWorkstationPreviewSessionVariant {
    return {
      ...extraProperties(json, ["data", "type"]),
      data: WorkstationPreviewSessionLogSerializer.parse(json["data"]),
      type: json["type"] ?? "workstation_preview_session",
    };
  },

  serialize(value: AuditLogEventWorkstationPreviewSessionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: WorkstationPreviewSessionLogSerializer.serialize(value.data),
      type: value.type ?? "workstation_preview_session",
    };
  },
};
