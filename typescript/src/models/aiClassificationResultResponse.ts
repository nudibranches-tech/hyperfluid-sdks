// this file is @generated
import { extraProperties } from "../json.js";
import { type SensitivityLevel, SensitivityLevelSerializer } from "./sensitivityLevel.js";
/** Response for AI classification result. */
export interface AiClassificationResultResponse {
  complianceTags: string[];
  confidence: number;
  reasoning: string;
  sensitivity: SensitivityLevel;
  tableFqdn: string;
}

/** Converts `AiClassificationResultResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiClassificationResultResponseSerializer = {
  parse(json: any): AiClassificationResultResponse {
    return {
      ...extraProperties(json, [
        "compliance_tags",
        "confidence",
        "reasoning",
        "sensitivity",
        "table_fqdn",
      ]),
      complianceTags: json["compliance_tags"],
      confidence: json["confidence"],
      reasoning: json["reasoning"],
      sensitivity: SensitivityLevelSerializer.parse(json["sensitivity"]),
      tableFqdn: json["table_fqdn"],
    };
  },

  serialize(value: AiClassificationResultResponse): any {
    return {
      ...extraProperties(value, [
        "complianceTags",
        "confidence",
        "reasoning",
        "sensitivity",
        "tableFqdn",
      ]),
      compliance_tags: value.complianceTags,
      confidence: value.confidence,
      reasoning: value.reasoning,
      sensitivity: SensitivityLevelSerializer.serialize(value.sensitivity),
      table_fqdn: value.tableFqdn,
    };
  },
};
