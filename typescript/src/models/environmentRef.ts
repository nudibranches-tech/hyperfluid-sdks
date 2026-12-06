// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EnvironmentClassification,
  EnvironmentClassificationSerializer,
} from "./environmentClassification.js";

export interface EnvironmentRef {
  classification: EnvironmentClassification | (string & {});
  slug: string;
}

/** Converts `EnvironmentRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentRefSerializer = {
  parse(json: any, path = "$"): EnvironmentRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["classification", "slug"]),
      classification: EnvironmentClassificationSerializer.parse(
        json["classification"],
        decodePath(path, "classification")
      ),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: EnvironmentRef): any {
    return {
      ...extraProperties(value, ["classification", "slug"]),
      classification: EnvironmentClassificationSerializer.serialize(value.classification),
      slug: value.slug,
    };
  },
};
