// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateDecisionScanPipelineRequest,
  UpdateDecisionScanPipelineRequestSerializer,
} from "./updateDecisionScanPipelineRequest.js";

export interface UpdatePipelineConfigRequestDecisionScanVariant
  extends UpdateDecisionScanPipelineRequest {
  type: "decision_scan";
}

/** Converts `UpdatePipelineConfigRequestDecisionScanVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestDecisionScanVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestDecisionScanVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "max_duration_minutes",
        "questions",
        "sample_rows",
        "schedule",
        "sensitivity",
        "source",
        "url",
      ]),
      ...pickProperties(UpdateDecisionScanPipelineRequestSerializer.parse(json, path), [
        "maxDurationMinutes",
        "questions",
        "sampleRows",
        "schedule",
        "sensitivity",
        "source",
        "url",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "decision_scan")
          : "decision_scan",
    };
  },

  serialize(value: UpdatePipelineConfigRequestDecisionScanVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "maxDurationMinutes",
        "questions",
        "sampleRows",
        "schedule",
        "sensitivity",
        "source",
        "url",
      ]),
      ...pickProperties(UpdateDecisionScanPipelineRequestSerializer.serialize(value), [
        "max_duration_minutes",
        "questions",
        "sample_rows",
        "schedule",
        "sensitivity",
        "source",
        "url",
      ]),
      type: value.type ?? "decision_scan",
    };
  },
};
