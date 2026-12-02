// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdProjectWarningClusterResourcesAllowedVariant {
  kind: "cluster_resources_allowed";
}

/** Converts `ArgocdProjectWarningClusterResourcesAllowedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdProjectWarningClusterResourcesAllowedVariantSerializer = {
  parse(json: any, path = "$"): ArgocdProjectWarningClusterResourcesAllowedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "cluster_resources_allowed")
          : "cluster_resources_allowed",
    };
  },

  serialize(value: ArgocdProjectWarningClusterResourcesAllowedVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "cluster_resources_allowed",
    };
  },
};
