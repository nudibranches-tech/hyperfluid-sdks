// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdApplicationDeletedLog,
  ArgocdApplicationDeletedLogSerializer,
} from "./argocdApplicationDeletedLog.js";
/** A member deleted an Argo CD application. */
export interface AuditLogEventArgocdApplicationDeletedVariant {
  data: ArgocdApplicationDeletedLog;
  type: "argocd_application_deleted";
}

/** Converts `AuditLogEventArgocdApplicationDeletedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventArgocdApplicationDeletedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventArgocdApplicationDeletedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ArgocdApplicationDeletedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "argocd_application_deleted")
          : "argocd_application_deleted",
    };
  },

  serialize(value: AuditLogEventArgocdApplicationDeletedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ArgocdApplicationDeletedLogSerializer.serialize(value.data),
      type: value.type ?? "argocd_application_deleted",
    };
  },
};
