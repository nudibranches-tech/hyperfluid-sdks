// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdAutoSyncPausedLog,
  ArgocdAutoSyncPausedLogSerializer,
} from "./argocdAutoSyncPausedLog.js";
/** A member paused an Argo CD application's auto-sync. */
export interface AuditLogEventArgocdAutoSyncPausedVariant {
  data: ArgocdAutoSyncPausedLog;
  type: "argocd_auto_sync_paused";
}

/** Converts `AuditLogEventArgocdAutoSyncPausedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventArgocdAutoSyncPausedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventArgocdAutoSyncPausedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ArgocdAutoSyncPausedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "argocd_auto_sync_paused")
          : "argocd_auto_sync_paused",
    };
  },

  serialize(value: AuditLogEventArgocdAutoSyncPausedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ArgocdAutoSyncPausedLogSerializer.serialize(value.data),
      type: value.type ?? "argocd_auto_sync_paused",
    };
  },
};
