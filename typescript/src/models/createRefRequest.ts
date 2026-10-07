// this file is @generated
import { extraProperties } from "../json.js";
import { type RefStatus, RefStatusSerializer } from "./refStatus.js";

export interface CreateRefRequest {
  key: string;
  pipelineChecksum: string;
  pipelineId: string;
  status?: RefStatus | null | undefined;
}

/** Converts `CreateRefRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateRefRequestSerializer = {
  parse(json: any): CreateRefRequest {
    return {
      ...extraProperties(json, ["key", "pipeline_checksum", "pipeline_id", "status"]),
      key: json["key"],
      pipelineChecksum: json["pipeline_checksum"],
      pipelineId: json["pipeline_id"],
      status:
        json["status"] != null
          ? RefStatusSerializer.parse(json["status"])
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
