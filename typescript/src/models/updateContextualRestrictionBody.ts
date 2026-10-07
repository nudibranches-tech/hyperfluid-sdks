// this file is @generated
import { extraProperties } from "../json.js";
/** Request to update a contextual restriction. */
export interface UpdateContextualRestrictionBody {
  dataSelector?: unknown | undefined;
  description?: string | null | undefined;
  enabled?: boolean | null | undefined;
  name?: string | null | undefined;
  priority?: number | null | undefined;
  userRequirement?: unknown | undefined;
}

/** Converts `UpdateContextualRestrictionBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateContextualRestrictionBodySerializer = {
  parse(json: any): UpdateContextualRestrictionBody {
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

  serialize(value: UpdateContextualRestrictionBody): any {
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
