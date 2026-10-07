// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/**
 * A typed, directed relationship between two Object Types — the analogue of
 * a JOIN between their backing tables. Relationships are modelled
 * explicitly, never inferred.
 */
export interface LinkType {
  apiName: string;
  /** One of [`LINK_CARDINALITIES`]. */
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
  parse(json: any): LinkType {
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
      apiName: json["api_name"],
      cardinality: json["cardinality"],
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      displayName: json["display_name"],
      id: json["id"],
      organizationId: json["organization_id"],
      sourceObjectTypeId: json["source_object_type_id"],
      sourceProperty: json["source_property"],
      targetObjectTypeId: json["target_object_type_id"],
      targetProperty: json["target_property"],
      updatedAt: parseDateTime(json["updated_at"]),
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
