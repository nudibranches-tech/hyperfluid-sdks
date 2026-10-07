// this file is @generated
import { extraProperties } from "../json.js";
import { type OrgFeature, OrgFeatureSerializer } from "./orgFeature.js";

export interface OrgFeatureState {
  enabled: boolean;
  feature: OrgFeature;
}

/** Converts `OrgFeatureState` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgFeatureStateSerializer = {
  parse(json: any): OrgFeatureState {
    return {
      ...extraProperties(json, ["enabled", "feature"]),
      enabled: json["enabled"],
      feature: OrgFeatureSerializer.parse(json["feature"]),
    };
  },

  serialize(value: OrgFeatureState): any {
    return {
      ...extraProperties(value, ["enabled", "feature"]),
      enabled: value.enabled,
      feature: OrgFeatureSerializer.serialize(value.feature),
    };
  },
};
