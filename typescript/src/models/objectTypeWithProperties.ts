// this file is @generated
import { extraProperties } from "../json.js";
import { type ObjectType, ObjectTypeSerializer } from "./objectType.js";
import {
  type PropertyDefinition,
  PropertyDefinitionSerializer,
} from "./propertyDefinition.js";
/**
 * [`ObjectType`] plus its [`PropertyDefinition`]s — what `get_object_type`
 * returns, so a single call gets the whole shape of the type.
 */
export interface ObjectTypeWithProperties {
  objectType: ObjectType;
  properties: PropertyDefinition[];
}

/** Converts `ObjectTypeWithProperties` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectTypeWithPropertiesSerializer = {
  parse(json: any): ObjectTypeWithProperties {
    return {
      ...extraProperties(json, ["object_type", "properties"]),
      objectType: ObjectTypeSerializer.parse(json["object_type"]),
      properties: json["properties"].map((item: any) =>
        PropertyDefinitionSerializer.parse(item)
      ),
    };
  },

  serialize(value: ObjectTypeWithProperties): any {
    return {
      ...extraProperties(value, ["objectType", "properties"]),
      object_type: ObjectTypeSerializer.serialize(value.objectType),
      properties: value.properties.map((item: any) =>
        PropertyDefinitionSerializer.serialize(item)
      ),
    };
  },
};
