// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** Response for a contextual restriction. */
export interface ContextualRestrictionResponse {
  createdAt: Date;
  dataDockId?: string | null | undefined;
  dataSelector: unknown;
  description?: string | null | undefined;
  enabled: boolean;
  id: string;
  name: string;
  organizationId: string;
  priority: number;
  updatedAt: Date;
  userRequirement: unknown;
}

/** Converts `ContextualRestrictionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContextualRestrictionResponseSerializer = {
  parse(json: any): ContextualRestrictionResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "data_dock_id",
        "data_selector",
        "description",
        "enabled",
        "id",
        "name",
        "organization_id",
        "priority",
        "updated_at",
        "user_requirement",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      dataDockId: json["data_dock_id"],
      dataSelector: json["data_selector"],
      description: json["description"],
      enabled: json["enabled"],
      id: json["id"],
      name: json["name"],
      organizationId: json["organization_id"],
      priority: json["priority"],
      updatedAt: parseDateTime(json["updated_at"]),
      userRequirement: json["user_requirement"],
    };
  },

  serialize(value: ContextualRestrictionResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "dataDockId",
        "dataSelector",
        "description",
        "enabled",
        "id",
        "name",
        "organizationId",
        "priority",
        "updatedAt",
        "userRequirement",
      ]),
      created_at: value.createdAt,
      data_dock_id: value.dataDockId,
      data_selector: value.dataSelector,
      description: value.description,
      enabled: value.enabled,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      priority: value.priority,
      updated_at: value.updatedAt,
      user_requirement: value.userRequirement,
    };
  },
};
