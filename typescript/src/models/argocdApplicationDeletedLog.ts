// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** A member deleted an application. */
export interface ArgocdApplicationDeletedLog {
  actor: string;
  argoInstance: string;
  cascade: boolean;
  harborId: string;
  organizationId: string;
  resourceId: string;
}

/** Converts `ArgocdApplicationDeletedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdApplicationDeletedLogSerializer = {
  parse(json: any, path = "$"): ArgocdApplicationDeletedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "argo_instance",
        "cascade",
        "harbor_id",
        "organization_id",
        "resource_id",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      argoInstance: decodeString(json["argo_instance"], path, "argo_instance"),
      cascade: decodeBoolean(json["cascade"], path, "cascade"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: ArgocdApplicationDeletedLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "argoInstance",
        "cascade",
        "harborId",
        "organizationId",
        "resourceId",
      ]),
      actor: value.actor,
      argo_instance: value.argoInstance,
      cascade: value.cascade,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      resource_id: value.resourceId,
    };
  },
};
