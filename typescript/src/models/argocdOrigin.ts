// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type ArgocdOriginAppOfAppsVariant,
  ArgocdOriginAppOfAppsVariantSerializer,
} from "./argocdOriginAppOfAppsVariant.js";
import {
  type ArgocdOriginApplicationSetVariant,
  ArgocdOriginApplicationSetVariantSerializer,
} from "./argocdOriginApplicationSetVariant.js";
import {
  type ArgocdOriginStandaloneVariant,
  ArgocdOriginStandaloneVariantSerializer,
} from "./argocdOriginStandaloneVariant.js";

export interface ArgocdOriginStandalone extends ArgocdOriginStandaloneVariant {
  kind: "standalone";
}
export interface ArgocdOriginApplicationSet extends ArgocdOriginApplicationSetVariant {
  kind: "application_set";
}
export interface ArgocdOriginAppOfApps extends ArgocdOriginAppOfAppsVariant {
  kind: "app_of_apps";
}

export type ArgocdOrigin =
  | ArgocdOriginStandalone
  | ArgocdOriginApplicationSet
  | ArgocdOriginAppOfApps;

/** Converts `ArgocdOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdOriginSerializer = {
  parse(json: any, path = "$"): ArgocdOrigin {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "standalone":
        return {
          ...ArgocdOriginStandaloneVariantSerializer.parse(json, path),
          kind: "standalone",
        };
      case "application_set":
        return {
          ...ArgocdOriginApplicationSetVariantSerializer.parse(json, path),
          kind: "application_set",
        };
      case "app_of_apps":
        return {
          ...ArgocdOriginAppOfAppsVariantSerializer.parse(json, path),
          kind: "app_of_apps",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: ArgocdOrigin): any {
    switch (value.kind) {
      case "standalone":
        return {
          ...ArgocdOriginStandaloneVariantSerializer.serialize(value),
          kind: "standalone",
        };
      case "application_set":
        return {
          ...ArgocdOriginApplicationSetVariantSerializer.serialize(value),
          kind: "application_set",
        };
      case "app_of_apps":
        return {
          ...ArgocdOriginAppOfAppsVariantSerializer.serialize(value),
          kind: "app_of_apps",
        };
      default:
        return value;
    }
  },
};
