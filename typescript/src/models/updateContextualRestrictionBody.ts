// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): UpdateContextualRestrictionBody {
    decodeObject(json, path);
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
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : json["enabled"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      priority:
        json["priority"] != null
          ? decodeInteger(json["priority"], path, "priority")
          : json["priority"],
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
