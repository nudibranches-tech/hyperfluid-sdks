// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * PATCH semantics are COALESCE-based: an absent/`null` field is left
 * unchanged, and a nullable field (`description`, `source_column`) cannot be
 * cleared back to `NULL` via PATCH — remapping a property away from a
 * physical column is delete+recreate for now.
 */
export interface UpdatePropertyDefinitionRequest {
  dataType?: string | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  isPrimaryKey?: boolean | null | undefined;
  isTitle?: boolean | null | undefined;
  sourceColumn?: string | null | undefined;
}

/** Converts `UpdatePropertyDefinitionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePropertyDefinitionRequestSerializer = {
  parse(json: any, path = "$"): UpdatePropertyDefinitionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "data_type",
        "description",
        "display_name",
        "is_primary_key",
        "is_title",
        "source_column",
      ]),
      dataType:
        json["data_type"] != null
          ? decodeString(json["data_type"], path, "data_type")
          : json["data_type"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      isPrimaryKey:
        json["is_primary_key"] != null
          ? decodeBoolean(json["is_primary_key"], path, "is_primary_key")
          : json["is_primary_key"],
      isTitle:
        json["is_title"] != null
          ? decodeBoolean(json["is_title"], path, "is_title")
          : json["is_title"],
      sourceColumn:
        json["source_column"] != null
          ? decodeString(json["source_column"], path, "source_column")
          : json["source_column"],
    };
  },

  serialize(value: UpdatePropertyDefinitionRequest): any {
    return {
      ...extraProperties(value, [
        "dataType",
        "description",
        "displayName",
        "isPrimaryKey",
        "isTitle",
        "sourceColumn",
      ]),
      data_type: value.dataType,
      description: value.description,
      display_name: value.displayName,
      is_primary_key: value.isPrimaryKey,
      is_title: value.isTitle,
      source_column: value.sourceColumn,
    };
  },
};
