// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): ObjectTypeWithProperties {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["object_type", "properties"]),
      objectType: ObjectTypeSerializer.parse(
        json["object_type"],
        decodePath(path, "object_type")
      ),
      properties: decodeList(
        json["properties"],
        path,
        "properties",
        (item: any, p: string, i: number) =>
          PropertyDefinitionSerializer.parse(item, decodePath(p, i))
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
