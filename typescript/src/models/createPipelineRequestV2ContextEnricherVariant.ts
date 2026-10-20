// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateContextEnricherPipelineRequest,
  CreateContextEnricherPipelineRequestSerializer,
} from "./createContextEnricherPipelineRequest.js";
/** ContextEnricher: enrich Iceberg table rows with L0 abstracts and L1 overviews via LLM */
export interface CreatePipelineRequestV2ContextEnricherVariant
  extends CreateContextEnricherPipelineRequest {
  type: "context_enricher";
}

/** Converts `CreatePipelineRequestV2ContextEnricherVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2ContextEnricherVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2ContextEnricherVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "classification",
        "destination",
        "pipeline",
        "source",
      ]),
      ...pickProperties(
        CreateContextEnricherPipelineRequestSerializer.parse(json, path),
        ["classification", "destination", "pipeline", "source"]
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "context_enricher")
          : "context_enricher",
    };
  },

  serialize(value: CreatePipelineRequestV2ContextEnricherVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "classification",
        "destination",
        "pipeline",
        "source",
      ]),
      ...pickProperties(CreateContextEnricherPipelineRequestSerializer.serialize(value), [
        "classification",
        "destination",
        "pipeline",
        "source",
      ]),
      type: value.type ?? "context_enricher",
    };
  },
};
