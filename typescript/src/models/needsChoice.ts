// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type FeatureRef, FeatureRefSerializer } from "./featureRef.js";
/** "That changes the <feature>. Add it to this change or start a new one?" */
export interface NeedsChoice {
  features: FeatureRef[];
}

/** Converts `NeedsChoice` values from (`parse`) and to (`serialize`) their JSON form. */
export const NeedsChoiceSerializer = {
  parse(json: any, path = "$"): NeedsChoice {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["features"]),
      features: decodeList(
        json["features"],
        path,
        "features",
        (item: any, p: string, i: number) =>
          FeatureRefSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: NeedsChoice): any {
    return {
      ...extraProperties(value, ["features"]),
      features: value.features.map((item: any) => FeatureRefSerializer.serialize(item)),
    };
  },
};
