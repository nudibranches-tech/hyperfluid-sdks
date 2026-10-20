// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type OrgFeatureState, OrgFeatureStateSerializer } from "./orgFeatureState.js";

export interface OrgFeaturesResponse {
  features: OrgFeatureState[];
}

/** Converts `OrgFeaturesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgFeaturesResponseSerializer = {
  parse(json: any, path = "$"): OrgFeaturesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["features"]),
      features: decodeList(
        json["features"],
        path,
        "features",
        (item: any, p: string, i: number) =>
          OrgFeatureStateSerializer.parse(item, decodePath(p, i))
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
