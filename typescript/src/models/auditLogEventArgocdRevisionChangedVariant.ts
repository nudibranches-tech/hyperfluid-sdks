// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdRevisionChangedLog,
  ArgocdRevisionChangedLogSerializer,
} from "./argocdRevisionChangedLog.js";
/** A member changed the revision an Argo CD application tracks. */
export interface AuditLogEventArgocdRevisionChangedVariant {
  data: ArgocdRevisionChangedLog;
  type: "argocd_revision_changed";
}

/** Converts `AuditLogEventArgocdRevisionChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventArgocdRevisionChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventArgocdRevisionChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ArgocdRevisionChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "argocd_revision_changed")
          : "argocd_revision_changed",
    };
  },

  serialize(value: AuditLogEventArgocdRevisionChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ArgocdRevisionChangedLogSerializer.serialize(value.data),
      type: value.type ?? "argocd_revision_changed",
    };
  },
};
