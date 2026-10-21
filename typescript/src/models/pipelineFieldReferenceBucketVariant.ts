// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An object-storage bucket, by name — which is how its page is addressed. */
export interface PipelineFieldReferenceBucketVariant {
  kind: "bucket";
  name: string;
}

/** Converts `PipelineFieldReferenceBucketVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineFieldReferenceBucketVariantSerializer = {
  parse(json: any, path = "$"): PipelineFieldReferenceBucketVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "bucket")
          : "bucket",
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: PipelineFieldReferenceBucketVariant): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: value.kind ?? "bucket",
      name: value.name,
    };
  },
};
