// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateLinkTypeRequest {
  apiName: string;
  cardinality: string;
  description?: string | null | undefined;
  displayName: string;
  sourceObjectTypeId: string;
  sourceProperty?: string | null | undefined;
  targetObjectTypeId: string;
  targetProperty?: string | null | undefined;
}

/** Converts `CreateLinkTypeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateLinkTypeRequestSerializer = {
  parse(json: any): CreateLinkTypeRequest {
    return {
      ...extraProperties(json, [
        "api_name",
        "cardinality",
        "description",
        "display_name",
        "source_object_type_id",
        "source_property",
        "target_object_type_id",
        "target_property",
      ]),
      apiName: json["api_name"],
      cardinality: json["cardinality"],
      description: json["description"],
      displayName: json["display_name"],
      sourceObjectTypeId: json["source_object_type_id"],
      sourceProperty: json["source_property"],
      targetObjectTypeId: json["target_object_type_id"],
      targetProperty: json["target_property"],
    };
  },

  serialize(value: CreateLinkTypeRequest): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "cardinality",
        "description",
        "displayName",
        "sourceObjectTypeId",
        "sourceProperty",
        "targetObjectTypeId",
        "targetProperty",
      ]),
      api_name: value.apiName,
      cardinality: value.cardinality,
      description: value.description,
      display_name: value.displayName,
      source_object_type_id: value.sourceObjectTypeId,
      source_property: value.sourceProperty,
      target_object_type_id: value.targetObjectTypeId,
      target_property: value.targetProperty,
    };
  },
};
