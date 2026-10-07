// this file is @generated
import { extraProperties } from "../json.js";
/** Request to create a contextual restriction. */
export interface CreateContextualRestrictionBody {
  dataSelector: unknown;
  description?: string | null | undefined;
  enabled?: boolean | null | undefined;
  name: string;
  priority?: number | null | undefined;
  userRequirement: unknown;
}

/** Converts `CreateContextualRestrictionBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateContextualRestrictionBodySerializer = {
  parse(json: any): CreateContextualRestrictionBody {
    return {
      ...extraProperties(json, [
        "data_selector",
        "description",
        "enabled",
        "name",
        "priority",
        "user_requirement",
      ]),
      dataSelector: json["data_selector"],
      description: json["description"],
      enabled: json["enabled"],
      name: json["name"],
      priority: json["priority"],
      userRequirement: json["user_requirement"],
    };
  },

  serialize(value: CreateContextualRestrictionBody): any {
    return {
      ...extraProperties(value, [
        "dataSelector",
        "description",
        "enabled",
        "name",
        "priority",
        "userRequirement",
      ]),
      data_selector: value.dataSelector,
      description: value.description,
      enabled: value.enabled,
      name: value.name,
      priority: value.priority,
      user_requirement: value.userRequirement,
    };
  },
};
