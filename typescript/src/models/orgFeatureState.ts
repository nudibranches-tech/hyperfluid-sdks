// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import { type OrgFeature, OrgFeatureSerializer } from "./orgFeature.js";

export interface OrgFeatureState {
  enabled: boolean;
  feature: OrgFeature | (string & {});
}

/** Converts `OrgFeatureState` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgFeatureStateSerializer = {
  parse(json: any, path = "$"): OrgFeatureState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["enabled", "feature"]),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      feature: OrgFeatureSerializer.parse(json["feature"], decodePath(path, "feature")),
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
