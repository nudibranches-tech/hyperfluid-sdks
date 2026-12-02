// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A member changed the revision an application tracks. */
export interface ArgocdRevisionChangedLog {
  actor: string;
  argoInstance: string;
  fromRevision: string;
  harborId: string;
  organizationId: string;
  resourceId: string;
  toRevision: string;
}

/** Converts `ArgocdRevisionChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdRevisionChangedLogSerializer = {
  parse(json: any, path = "$"): ArgocdRevisionChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "argo_instance",
        "from_revision",
        "harbor_id",
        "organization_id",
        "resource_id",
        "to_revision",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      argoInstance: decodeString(json["argo_instance"], path, "argo_instance"),
      fromRevision: decodeString(json["from_revision"], path, "from_revision"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      toRevision: decodeString(json["to_revision"], path, "to_revision"),
    };
  },

  serialize(value: ArgocdRevisionChangedLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "argoInstance",
        "fromRevision",
        "harborId",
        "organizationId",
        "resourceId",
        "toRevision",
      ]),
      actor: value.actor,
      argo_instance: value.argoInstance,
      from_revision: value.fromRevision,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      resource_id: value.resourceId,
      to_revision: value.toRevision,
    };
  },
};
