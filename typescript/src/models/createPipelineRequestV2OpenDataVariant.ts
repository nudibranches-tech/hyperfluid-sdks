// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateOpenDataPipelineRequest,
  CreateOpenDataPipelineRequestSerializer,
} from "./createOpenDataPipelineRequest.js";
/** OpenData: download open data CSV and load into Iceberg table */
export interface CreatePipelineRequestV2OpenDataVariant
  extends CreateOpenDataPipelineRequest {
  type: "open_data";
}

/** Converts `CreatePipelineRequestV2OpenDataVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2OpenDataVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2OpenDataVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "destination", "pipeline", "source"]),
      ...pickProperties(CreateOpenDataPipelineRequestSerializer.parse(json, path), [
        "destination",
        "pipeline",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "open_data")
          : "open_data",
    };
  },

  serialize(value: CreatePipelineRequestV2OpenDataVariant): any {
    return {
      ...extraProperties(value, ["type", "destination", "pipeline", "source"]),
      ...pickProperties(CreateOpenDataPipelineRequestSerializer.serialize(value), [
        "destination",
        "pipeline",
        "source",
      ]),
      type: value.type ?? "open_data",
    };
  },
};
