// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type OrgFeature, OrgFeatureSerializer } from "./orgFeature.js";
/** A product (an [`OrgFeature`]) the organization does not have yet. */
export interface FeatureRequest {
  feature: OrgFeature;
}

/** Converts `FeatureRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const FeatureRequestSerializer = {
  parse(json: any, path = "$"): FeatureRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["feature"]),
      feature: OrgFeatureSerializer.parse(json["feature"], decodePath(path, "feature")),
    };
  },

  serialize(value: FeatureRequest): any {
    return {
      ...extraProperties(value, ["feature"]),
      feature: OrgFeatureSerializer.serialize(value.feature),
    };
  },
};
