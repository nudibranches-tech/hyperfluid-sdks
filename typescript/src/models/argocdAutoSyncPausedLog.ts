// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A member paused an application's auto-sync. */
export interface ArgocdAutoSyncPausedLog {
  actor: string;
  argoInstance: string;
  harborId: string;
  organizationId: string;
  reason: string;
  resourceId: string;
}

/** Converts `ArgocdAutoSyncPausedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdAutoSyncPausedLogSerializer = {
  parse(json: any, path = "$"): ArgocdAutoSyncPausedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "argo_instance",
        "harbor_id",
        "organization_id",
        "reason",
        "resource_id",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      argoInstance: decodeString(json["argo_instance"], path, "argo_instance"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      reason: decodeString(json["reason"], path, "reason"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: ArgocdAutoSyncPausedLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "argoInstance",
        "harborId",
        "organizationId",
        "reason",
        "resourceId",
      ]),
      actor: value.actor,
      argo_instance: value.argoInstance,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      reason: value.reason,
      resource_id: value.resourceId,
    };
  },
};
