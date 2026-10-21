// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateFileRouterPipelineRequest,
  CreateFileRouterPipelineRequestSerializer,
} from "./createFileRouterPipelineRequest.js";
/** FileRouter: S3-to-S3 routing based on labels */
export interface CreatePipelineRequestV2FileRouterVariant
  extends CreateFileRouterPipelineRequest {
  type: "file_router";
}

/** Converts `CreatePipelineRequestV2FileRouterVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2FileRouterVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2FileRouterVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "default_route",
        "pipeline",
        "routing_rules",
        "source",
      ]),
      ...pickProperties(CreateFileRouterPipelineRequestSerializer.parse(json, path), [
        "defaultRoute",
        "pipeline",
        "routingRules",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "file_router")
          : "file_router",
    };
  },

  serialize(value: CreatePipelineRequestV2FileRouterVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "defaultRoute",
        "pipeline",
        "routingRules",
        "source",
      ]),
      ...pickProperties(CreateFileRouterPipelineRequestSerializer.serialize(value), [
        "default_route",
        "pipeline",
        "routing_rules",
        "source",
      ]),
      type: value.type ?? "file_router",
    };
  },
};
