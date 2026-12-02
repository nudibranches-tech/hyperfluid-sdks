// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** A member asked Argo CD to sync an application. */
export interface ArgocdSyncRequestedLog {
  actor: string;
  argoInstance: string;
  harborId: string;
  organizationId: string;
  prune: boolean;
  resourceId: string;
}

/** Converts `ArgocdSyncRequestedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdSyncRequestedLogSerializer = {
  parse(json: any, path = "$"): ArgocdSyncRequestedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "argo_instance",
        "harbor_id",
        "organization_id",
        "prune",
        "resource_id",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      argoInstance: decodeString(json["argo_instance"], path, "argo_instance"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      prune: decodeBoolean(json["prune"], path, "prune"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: ArgocdSyncRequestedLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "argoInstance",
        "harborId",
        "organizationId",
        "prune",
        "resourceId",
      ]),
      actor: value.actor,
      argo_instance: value.argoInstance,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      prune: value.prune,
      resource_id: value.resourceId,
    };
  },
};
