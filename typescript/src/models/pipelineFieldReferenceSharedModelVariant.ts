// this file is @generated
import { extraProperties } from "../json.js";
/** A model served by the LLM Gateway, by catalog name. */
export interface PipelineFieldReferenceSharedModelVariant {
  kind: "shared_model";
  name: string;
}

/** Converts `PipelineFieldReferenceSharedModelVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineFieldReferenceSharedModelVariantSerializer = {
  parse(json: any): PipelineFieldReferenceSharedModelVariant {
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind: json["kind"] ?? "shared_model",
      name: json["name"],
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
