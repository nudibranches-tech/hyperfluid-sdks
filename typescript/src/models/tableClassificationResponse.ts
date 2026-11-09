// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SensitivityLevel, SensitivityLevelSerializer } from "./sensitivityLevel.js";
/** Response for a table classification. */
export interface TableClassificationResponse {
  aiConfidence?: number | null | undefined;
  aiGenerated: boolean;
  aiReasoning?: string | null | undefined;
  classifiedAt: Date;
  classifiedBy?: string | null | undefined;
  complianceTags: string[];
  createdAt: Date;
  dataDockId: string;
  id: string;
  organizationId: string;
  sensitivity: SensitivityLevel | (string & {});
  tableFqdn: string;
  updatedAt: Date;
}

/** Converts `TableClassificationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableClassificationResponseSerializer = {
  parse(json: any, path = "$"): TableClassificationResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ai_confidence",
        "ai_generated",
        "ai_reasoning",
        "classified_at",
        "classified_by",
        "compliance_tags",
        "created_at",
        "data_dock_id",
        "id",
        "organization_id",
        "sensitivity",
        "table_fqdn",
        "updated_at",
      ]),
      aiConfidence:
        json["ai_confidence"] != null
          ? decodeNumber(json["ai_confidence"], path, "ai_confidence")
          : json["ai_confidence"],
      aiGenerated: decodeBoolean(json["ai_generated"], path, "ai_generated"),
      aiReasoning:
        json["ai_reasoning"] != null
          ? decodeString(json["ai_reasoning"], path, "ai_reasoning")
          : json["ai_reasoning"],
      classifiedAt: decodeDateTime(json["classified_at"], path, "classified_at"),
      classifiedBy:
        json["classified_by"] != null
          ? decodeString(json["classified_by"], path, "classified_by")
          : json["classified_by"],
      complianceTags: decodeList(
        json["compliance_tags"],
        path,
        "compliance_tags",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      sensitivity: SensitivityLevelSerializer.parse(
        json["sensitivity"],
        decodePath(path, "sensitivity")
      ),
      tableFqdn: decodeString(json["table_fqdn"], path, "table_fqdn"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: TableClassificationResponse): any {
    return {
      ...extraProperties(value, [
        "aiConfidence",
        "aiGenerated",
        "aiReasoning",
        "classifiedAt",
        "classifiedBy",
        "complianceTags",
        "createdAt",
        "dataDockId",
        "id",
        "organizationId",
        "sensitivity",
        "tableFqdn",
        "updatedAt",
      ]),
      ai_confidence: value.aiConfidence,
      ai_generated: value.aiGenerated,
      ai_reasoning: value.aiReasoning,
      classified_at: value.classifiedAt,
      classified_by: value.classifiedBy,
      compliance_tags: value.complianceTags,
      created_at: value.createdAt,
      data_dock_id: value.dataDockId,
      id: value.id,
      organization_id: value.organizationId,
      sensitivity: SensitivityLevelSerializer.serialize(value.sensitivity),
      table_fqdn: value.tableFqdn,
      updated_at: value.updatedAt,
    };
  },
};
