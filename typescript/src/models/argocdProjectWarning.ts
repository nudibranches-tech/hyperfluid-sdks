// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type ArgocdProjectWarningClusterResourcesAllowedVariant,
  ArgocdProjectWarningClusterResourcesAllowedVariantSerializer,
} from "./argocdProjectWarningClusterResourcesAllowedVariant.js";
import {
  type ArgocdProjectWarningDestinationOutsideEnvironmentsVariant,
  ArgocdProjectWarningDestinationOutsideEnvironmentsVariantSerializer,
} from "./argocdProjectWarningDestinationOutsideEnvironmentsVariant.js";
import {
  type ArgocdProjectWarningProjectUnreadableVariant,
  ArgocdProjectWarningProjectUnreadableVariantSerializer,
} from "./argocdProjectWarningProjectUnreadableVariant.js";

export interface ArgocdProjectWarningDestinationOutsideEnvironments
  extends ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
  kind: "destination_outside_environments";
}
export interface ArgocdProjectWarningClusterResourcesAllowed
  extends ArgocdProjectWarningClusterResourcesAllowedVariant {
  kind: "cluster_resources_allowed";
}
export interface ArgocdProjectWarningProjectUnreadable
  extends ArgocdProjectWarningProjectUnreadableVariant {
  kind: "project_unreadable";
}

/** What the AppProject check found beyond the org's environments. */
export type ArgocdProjectWarning =
  | ArgocdProjectWarningDestinationOutsideEnvironments
  | ArgocdProjectWarningClusterResourcesAllowed
  | ArgocdProjectWarningProjectUnreadable;

/** Converts `ArgocdProjectWarning` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdProjectWarningSerializer = {
  parse(json: any, path = "$"): ArgocdProjectWarning {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "destination_outside_environments":
        return {
          ...ArgocdProjectWarningDestinationOutsideEnvironmentsVariantSerializer.parse(
            json,
            path
          ),
          kind: "destination_outside_environments",
        };
      case "cluster_resources_allowed":
        return {
          ...ArgocdProjectWarningClusterResourcesAllowedVariantSerializer.parse(
            json,
            path
          ),
          kind: "cluster_resources_allowed",
        };
      case "project_unreadable":
        return {
          ...ArgocdProjectWarningProjectUnreadableVariantSerializer.parse(json, path),
          kind: "project_unreadable",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: ArgocdProjectWarning): any {
    switch (value.kind) {
      case "destination_outside_environments":
        return {
          ...ArgocdProjectWarningDestinationOutsideEnvironmentsVariantSerializer.serialize(
            value
          ),
          kind: "destination_outside_environments",
        };
      case "cluster_resources_allowed":
        return {
          ...ArgocdProjectWarningClusterResourcesAllowedVariantSerializer.serialize(
            value
          ),
          kind: "cluster_resources_allowed",
        };
      case "project_unreadable":
        return {
          ...ArgocdProjectWarningProjectUnreadableVariantSerializer.serialize(value),
          kind: "project_unreadable",
        };
      default:
        return value;
    }
  },
};
