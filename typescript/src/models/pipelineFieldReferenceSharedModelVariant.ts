// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A model served by the LLM Gateway, by catalog name. */
export interface PipelineFieldReferenceSharedModelVariant {
  kind: "shared_model";
  name: string;
}

/** Converts `PipelineFieldReferenceSharedModelVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineFieldReferenceSharedModelVariantSerializer = {
  parse(json: any, path = "$"): PipelineFieldReferenceSharedModelVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "shared_model")
          : "shared_model",
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: PipelineFieldReferenceSharedModelVariant): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: value.kind ?? "shared_model",
      name: value.name,
    };
  },
};
