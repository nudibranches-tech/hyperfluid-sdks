// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** A member resumed an application's auto-sync. */
export interface ArgocdAutoSyncResumedLog {
  actor: string;
  argoInstance: string;
  harborId: string;
  organizationId: string;
  resourceId: string;
  restoreOriginalRevision: boolean;
}

/** Converts `ArgocdAutoSyncResumedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdAutoSyncResumedLogSerializer = {
  parse(json: any, path = "$"): ArgocdAutoSyncResumedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "argo_instance",
        "harbor_id",
        "organization_id",
        "resource_id",
        "restore_original_revision",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      argoInstance: decodeString(json["argo_instance"], path, "argo_instance"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      restoreOriginalRevision: decodeBoolean(
        json["restore_original_revision"],
        path,
        "restore_original_revision"
      ),
    };
  },

  serialize(value: ArgocdAutoSyncResumedLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "argoInstance",
        "harborId",
        "organizationId",
        "resourceId",
        "restoreOriginalRevision",
      ]),
      actor: value.actor,
      argo_instance: value.argoInstance,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      resource_id: value.resourceId,
      restore_original_revision: value.restoreOriginalRevision,
    };
  },
};
