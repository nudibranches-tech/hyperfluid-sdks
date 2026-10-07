// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  sensitivity: SensitivityLevel;
  tableFqdn: string;
  updatedAt: Date;
}

/** Converts `TableClassificationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableClassificationResponseSerializer = {
  parse(json: any): TableClassificationResponse {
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
      aiConfidence: json["ai_confidence"],
      aiGenerated: json["ai_generated"],
      aiReasoning: json["ai_reasoning"],
      classifiedAt: parseDateTime(json["classified_at"]),
      classifiedBy: json["classified_by"],
      complianceTags: json["compliance_tags"],
      createdAt: parseDateTime(json["created_at"]),
      dataDockId: json["data_dock_id"],
      id: json["id"],
      organizationId: json["organization_id"],
      sensitivity: SensitivityLevelSerializer.parse(json["sensitivity"]),
      tableFqdn: json["table_fqdn"],
      updatedAt: parseDateTime(json["updated_at"]),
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
