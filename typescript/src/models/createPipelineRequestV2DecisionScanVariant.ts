// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type CreateDecisionScanPipelineRequest,
  CreateDecisionScanPipelineRequestSerializer,
} from "./createDecisionScanPipelineRequest.js";
/**
 * DecisionScan: label an Iceberg table's columns with a decision model and
 * raise its sensitivity level (#5186)
 */
export interface CreatePipelineRequestV2DecisionScanVariant
  extends CreateDecisionScanPipelineRequest {
  type: "decision_scan";
}

/** Converts `CreatePipelineRequestV2DecisionScanVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2DecisionScanVariantSerializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2DecisionScanVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "pipeline",
        "questions",
        "sample_rows",
        "sensitivity",
        "source",
        "url",
      ]),
      ...pickProperties(CreateDecisionScanPipelineRequestSerializer.parse(json, path), [
        "pipeline",
        "questions",
        "sampleRows",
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

  serialize(value: CreatePipelineRequestV2DecisionScanVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "pipeline",
        "questions",
        "sampleRows",
        "sensitivity",
        "source",
        "url",
      ]),
      ...pickProperties(CreateDecisionScanPipelineRequestSerializer.serialize(value), [
        "pipeline",
        "questions",
        "sample_rows",
        "sensitivity",
        "source",
        "url",
      ]),
      type: value.type ?? "decision_scan",
    };
  },
};
