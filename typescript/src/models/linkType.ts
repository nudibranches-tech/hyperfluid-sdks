// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * A typed, directed relationship between two Object Types — the analogue of
 * a JOIN between their backing tables. Relationships are modelled
 * explicitly, never inferred.
 */
export interface LinkType {
  apiName: string;
  /** `one_to_one`, `one_to_many` or `many_to_many`. */
  cardinality: string;
  createdAt: Date;
  description?: string | null | undefined;
  displayName: string;
  id: string;
  organizationId: string;
  sourceObjectTypeId: string;
  sourceProperty?: string | null | undefined;
  targetObjectTypeId: string;
  targetProperty?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `LinkType` values from (`parse`) and to (`serialize`) their JSON form. */
export const LinkTypeSerializer = {
  parse(json: any, path = "$"): LinkType {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_name",
        "cardinality",
        "created_at",
        "description",
        "display_name",
        "id",
        "organization_id",
        "source_object_type_id",
        "source_property",
        "target_object_type_id",
        "target_property",
        "updated_at",
      ]),
      apiName: decodeString(json["api_name"], path, "api_name"),
      cardinality: decodeString(json["cardinality"], path, "cardinality"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      sourceObjectTypeId: decodeString(
        json["source_object_type_id"],
        path,
        "source_object_type_id"
      ),
      sourceProperty:
        json["source_property"] != null
          ? decodeString(json["source_property"], path, "source_property")
          : json["source_property"],
      targetObjectTypeId: decodeString(
        json["target_object_type_id"],
        path,
        "target_object_type_id"
      ),
      targetProperty:
        json["target_property"] != null
          ? decodeString(json["target_property"], path, "target_property")
          : json["target_property"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: LinkType): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "cardinality",
        "createdAt",
        "description",
        "displayName",
        "id",
        "organizationId",
        "sourceObjectTypeId",
        "sourceProperty",
        "targetObjectTypeId",
        "targetProperty",
        "updatedAt",
      ]),
      api_name: value.apiName,
      cardinality: value.cardinality,
      created_at: value.createdAt,
      description: value.description,
      display_name: value.displayName,
      id: value.id,
      organization_id: value.organizationId,
      source_object_type_id: value.sourceObjectTypeId,
      source_property: value.sourceProperty,
      target_object_type_id: value.targetObjectTypeId,
      target_property: value.targetProperty,
      updated_at: value.updatedAt,
    };
  },
};
