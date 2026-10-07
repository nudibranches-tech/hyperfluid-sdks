// this file is @generated
import { extraProperties } from "../json.js";
/**
 * The two endpoints (`source_object_type_id`/`target_object_type_id`) are
 * absent — like `ObjectType::api_name`, they are the link's structural
 * identity; retargeting a link is modelled as delete+recreate.
 *
 * PATCH semantics are COALESCE-based: an absent/`null` field is left
 * unchanged, and the nullable join columns (`source_property`/
 * `target_property`) cannot be cleared back to `NULL` via PATCH.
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
  parse(json: any): UpdateLinkTypeRequest {
    return {
      ...extraProperties(json, [
        "cardinality",
        "description",
        "display_name",
        "source_property",
        "target_property",
      ]),
      cardinality: json["cardinality"],
      description: json["description"],
      displayName: json["display_name"],
      sourceProperty: json["source_property"],
      targetProperty: json["target_property"],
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
