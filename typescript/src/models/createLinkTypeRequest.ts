// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): CreateLinkTypeRequest {
    decodeObject(json, path);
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
      apiName: decodeString(json["api_name"], path, "api_name"),
      cardinality: decodeString(json["cardinality"], path, "cardinality"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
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
