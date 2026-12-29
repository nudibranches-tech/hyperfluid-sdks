// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Update of a link type. Its two endpoints (`source_object_type_id`, `target_object_type_id`)
 * cannot change: delete the link type and create another.
 */
export interface UpdateLinkTypeRequest {
  cardinality?: string | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  sourceProperty?: string | null | undefined;
  targetProperty?: string | null | undefined;
}

/** Converts `UpdateLinkTypeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateLinkTypeRequestSerializer = {
  parse(json: any, path = "$"): UpdateLinkTypeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cardinality",
        "description",
        "display_name",
        "source_property",
        "target_property",
      ]),
      cardinality:
        json["cardinality"] != null
          ? decodeString(json["cardinality"], path, "cardinality")
          : json["cardinality"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      sourceProperty:
        json["source_property"] != null
          ? decodeString(json["source_property"], path, "source_property")
          : json["source_property"],
      targetProperty:
        json["target_property"] != null
          ? decodeString(json["target_property"], path, "target_property")
          : json["target_property"],
    };
  },

  serialize(value: UpdateLinkTypeRequest): any {
    return {
      ...extraProperties(value, [
        "cardinality",
        "description",
        "displayName",
        "sourceProperty",
        "targetProperty",
      ]),
      cardinality: value.cardinality,
      description: value.description,
      display_name: value.displayName,
      source_property: value.sourceProperty,
      target_property: value.targetProperty,
    };
  },
};
