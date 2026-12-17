// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateContextEnricherPipelineRequest,
  UpdateContextEnricherPipelineRequestSerializer,
} from "./updateContextEnricherPipelineRequest.js";

export interface UpdatePipelineConfigRequestContextEnricherVariant
  extends UpdateContextEnricherPipelineRequest {
  type: "context_enricher";
}

/** Converts `UpdatePipelineConfigRequestContextEnricherVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestContextEnricherVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestContextEnricherVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "classification",
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
      ...pickProperties(
        UpdateContextEnricherPipelineRequestSerializer.parse(json, path),
        ["classification", "destination", "maxDurationMinutes", "schedule", "source"]
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "context_enricher")
          : "context_enricher",
    };
  },

  serialize(value: UpdatePipelineConfigRequestContextEnricherVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "classification",
        "destination",
        "maxDurationMinutes",
        "schedule",
        "source",
      ]),
      ...pickProperties(UpdateContextEnricherPipelineRequestSerializer.serialize(value), [
        "classification",
        "destination",
        "max_duration_minutes",
        "schedule",
        "source",
      ]),
      type: value.type ?? "context_enricher",
    };
  },
};
