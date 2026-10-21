// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateFileSorterRequest,
  CreateFileSorterRequestSerializer,
} from "./createFileSorterRequest.js";
/** FileSorter: PDF OCR + Classification + Routing */
export interface CreatePipelineRequestV2FileSorterVariant
  extends CreateFileSorterRequest {
  type: "file_sorter";
}

/** Converts `CreatePipelineRequestV2FileSorterVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2FileSorterVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2FileSorterVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "classification",
        "destination",
        "metadata_storage",
        "pipeline",
        "routing",
        "source",
      ]),
      ...pickProperties(CreateFileSorterRequestSerializer.parse(json, path), [
        "classification",
        "destination",
        "metadataStorage",
        "pipeline",
        "routing",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "file_sorter")
          : "file_sorter",
    };
  },

  serialize(value: CreatePipelineRequestV2FileSorterVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "classification",
        "destination",
        "metadataStorage",
        "pipeline",
        "routing",
        "source",
      ]),
      ...pickProperties(CreateFileSorterRequestSerializer.serialize(value), [
        "classification",
        "destination",
        "metadata_storage",
        "pipeline",
        "routing",
        "source",
      ]),
      type: value.type ?? "file_sorter",
    };
  },
};
