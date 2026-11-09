// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SensitivityLevel, SensitivityLevelSerializer } from "./sensitivityLevel.js";
/** Response for AI classification result. */
export interface AiClassificationResultResponse {
  complianceTags: string[];
  confidence: number;
  reasoning: string;
  sensitivity: SensitivityLevel | (string & {});
  tableFqdn: string;
}

/** Converts `AiClassificationResultResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiClassificationResultResponseSerializer = {
  parse(json: any, path = "$"): AiClassificationResultResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "compliance_tags",
        "confidence",
        "reasoning",
        "sensitivity",
        "table_fqdn",
      ]),
      complianceTags: decodeList(
        json["compliance_tags"],
        path,
        "compliance_tags",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      confidence: decodeNumber(json["confidence"], path, "confidence"),
      reasoning: decodeString(json["reasoning"], path, "reasoning"),
      sensitivity: SensitivityLevelSerializer.parse(
        json["sensitivity"],
        decodePath(path, "sensitivity")
      ),
      tableFqdn: decodeString(json["table_fqdn"], path, "table_fqdn"),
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
