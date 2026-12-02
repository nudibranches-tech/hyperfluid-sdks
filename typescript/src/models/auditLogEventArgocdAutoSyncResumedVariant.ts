// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdAutoSyncResumedLog,
  ArgocdAutoSyncResumedLogSerializer,
} from "./argocdAutoSyncResumedLog.js";
/** A member resumed an Argo CD application's auto-sync. */
export interface AuditLogEventArgocdAutoSyncResumedVariant {
  data: ArgocdAutoSyncResumedLog;
  type: "argocd_auto_sync_resumed";
}

/** Converts `AuditLogEventArgocdAutoSyncResumedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventArgocdAutoSyncResumedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventArgocdAutoSyncResumedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ArgocdAutoSyncResumedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "argocd_auto_sync_resumed")
          : "argocd_auto_sync_resumed",
    };
  },

  serialize(value: AuditLogEventArgocdAutoSyncResumedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ArgocdAutoSyncResumedLogSerializer.serialize(value.data),
      type: value.type ?? "argocd_auto_sync_resumed",
    };
  },
};
