// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * A typed attribute of an Object Type, optionally mapped to a physical
 * column of the backing table. `data_type` is a free-form semantic type
 * (string/integer/double/boolean/date/timestamp/geo/array/struct/...),
 * intentionally not a Rust enum — same posture as the migration's own
 * comment: the vocabulary must evolve without a schema migration.
 */
export interface PropertyDefinition {
  apiName: string;
  createdAt: Date;
  dataType: string;
  description?: string | null | undefined;
  displayName: string;
  id: string;
  isPrimaryKey: boolean;
  isTitle: boolean;
  objectTypeId: string;
  sourceColumn?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `PropertyDefinition` values from (`parse`) and to (`serialize`) their JSON form. */
export const PropertyDefinitionSerializer = {
  parse(json: any, path = "$"): PropertyDefinition {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_name",
        "created_at",
        "data_type",
        "description",
        "display_name",
        "id",
        "is_primary_key",
        "is_title",
        "object_type_id",
        "source_column",
        "updated_at",
      ]),
      apiName: decodeString(json["api_name"], path, "api_name"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataType: decodeString(json["data_type"], path, "data_type"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      id: decodeString(json["id"], path, "id"),
      isPrimaryKey: decodeBoolean(json["is_primary_key"], path, "is_primary_key"),
      isTitle: decodeBoolean(json["is_title"], path, "is_title"),
      objectTypeId: decodeString(json["object_type_id"], path, "object_type_id"),
      sourceColumn:
        json["source_column"] != null
          ? decodeString(json["source_column"], path, "source_column")
          : json["source_column"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: PropertyDefinition): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "createdAt",
        "dataType",
        "description",
        "displayName",
        "id",
        "isPrimaryKey",
        "isTitle",
        "objectTypeId",
        "sourceColumn",
        "updatedAt",
      ]),
      api_name: value.apiName,
      created_at: value.createdAt,
      data_type: value.dataType,
      description: value.description,
      display_name: value.displayName,
      id: value.id,
      is_primary_key: value.isPrimaryKey,
      is_title: value.isTitle,
      object_type_id: value.objectTypeId,
      source_column: value.sourceColumn,
      updated_at: value.updatedAt,
    };
  },
};
