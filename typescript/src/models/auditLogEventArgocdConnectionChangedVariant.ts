// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdConnectionChangedLog,
  ArgocdConnectionChangedLogSerializer,
} from "./argocdConnectionChangedLog.js";
/** The organization's Argo CD connection was created, changed or removed (ADR-0081). */
export interface AuditLogEventArgocdConnectionChangedVariant {
  data: ArgocdConnectionChangedLog;
  type: "argocd_connection_changed";
}

/** Converts `AuditLogEventArgocdConnectionChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventArgocdConnectionChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventArgocdConnectionChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ArgocdConnectionChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "argocd_connection_changed")
          : "argocd_connection_changed",
    };
  },

  serialize(value: AuditLogEventArgocdConnectionChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ArgocdConnectionChangedLogSerializer.serialize(value.data),
      type: value.type ?? "argocd_connection_changed",
    };
  },
};
