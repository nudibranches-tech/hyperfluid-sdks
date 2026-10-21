// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RefStatus, RefStatusSerializer } from "./refStatus.js";

export interface CreateRefRequest {
  key: string;
  pipelineChecksum: string;
  pipelineId: string;
  status?: RefStatus | null | undefined;
}

/** Converts `CreateRefRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateRefRequestSerializer = {
  parse(json: any, path = "$"): CreateRefRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "pipeline_checksum", "pipeline_id", "status"]),
      key: decodeString(json["key"], path, "key"),
      pipelineChecksum: decodeString(
        json["pipeline_checksum"],
        path,
        "pipeline_checksum"
      ),
      pipelineId: decodeString(json["pipeline_id"], path, "pipeline_id"),
      status:
        json["status"] != null
          ? RefStatusSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
    };
  },

  serialize(value: CreateRefRequest): any {
    return {
      ...extraProperties(value, ["key", "pipelineChecksum", "pipelineId", "status"]),
      key: value.key,
      pipeline_checksum: value.pipelineChecksum,
      pipeline_id: value.pipelineId,
      status:
        value.status != null ? RefStatusSerializer.serialize(value.status) : value.status,
    };
  },
};
