// this file is @generated
import { extraProperties } from "../json.js";
import { type OrgFeatureState, OrgFeatureStateSerializer } from "./orgFeatureState.js";

export interface OrgFeaturesResponse {
  features: OrgFeatureState[];
}

/** Converts `OrgFeaturesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgFeaturesResponseSerializer = {
  parse(json: any): OrgFeaturesResponse {
    return {
      ...extraProperties(json, ["features"]),
      features: json["features"].map((item: any) =>
        OrgFeatureStateSerializer.parse(item)
      ),
    };
  },

  serialize(value: OrgFeaturesResponse): any {
    return {
      ...extraProperties(value, ["features"]),
      features: value.features.map((item: any) =>
        OrgFeatureStateSerializer.serialize(item)
      ),
    };
  },
};
