// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdSyncRequestedLog,
  ArgocdSyncRequestedLogSerializer,
} from "./argocdSyncRequestedLog.js";
/** A member asked Argo CD to sync an application. */
export interface AuditLogEventArgocdSyncRequestedVariant {
  data: ArgocdSyncRequestedLog;
  type: "argocd_sync_requested";
}

/** Converts `AuditLogEventArgocdSyncRequestedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventArgocdSyncRequestedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventArgocdSyncRequestedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ArgocdSyncRequestedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "argocd_sync_requested")
          : "argocd_sync_requested",
    };
  },

  serialize(value: AuditLogEventArgocdSyncRequestedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ArgocdSyncRequestedLogSerializer.serialize(value.data),
      type: value.type ?? "argocd_sync_requested",
    };
  },
};
