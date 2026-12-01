// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type FeatureRequest, FeatureRequestSerializer } from "./featureRequest.js";

export interface RequestPayloadFeatureVariant {
  kind: "feature";
  payload: FeatureRequest;
}

/** Converts `RequestPayloadFeatureVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestPayloadFeatureVariantSerializer = {
  parse(json: any, path = "$"): RequestPayloadFeatureVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "payload"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "feature")
          : "feature",
      payload: FeatureRequestSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: RequestPayloadFeatureVariant): any {
    return {
      ...extraProperties(value, ["kind", "payload"]),
      kind: value.kind ?? "feature",
      payload: FeatureRequestSerializer.serialize(value.payload),
    };
  },
};
