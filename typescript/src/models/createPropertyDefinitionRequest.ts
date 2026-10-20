// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface CreatePropertyDefinitionRequest {
  apiName: string;
  dataType: string;
  description?: string | null | undefined;
  displayName: string;
  isPrimaryKey?: boolean | undefined;
  isTitle?: boolean | undefined;
  sourceColumn?: string | null | undefined;
}

/** Converts `CreatePropertyDefinitionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePropertyDefinitionRequestSerializer = {
  parse(json: any, path = "$"): CreatePropertyDefinitionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_name",
        "data_type",
        "description",
        "display_name",
        "is_primary_key",
        "is_title",
        "source_column",
      ]),
      apiName: decodeString(json["api_name"], path, "api_name"),
      dataType: decodeString(json["data_type"], path, "data_type"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      isPrimaryKey:
        json["is_primary_key"] != null
          ? decodeBoolean(json["is_primary_key"], path, "is_primary_key")
          : undefined,
      isTitle:
        json["is_title"] != null
          ? decodeBoolean(json["is_title"], path, "is_title")
          : undefined,
      sourceColumn:
        json["source_column"] != null
          ? decodeString(json["source_column"], path, "source_column")
          : json["source_column"],
    };
  },

  serialize(value: CreatePropertyDefinitionRequest): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "dataType",
        "description",
        "displayName",
        "isPrimaryKey",
        "isTitle",
        "sourceColumn",
      ]),
      api_name: value.apiName,
      data_type: value.dataType,
      description: value.description,
      display_name: value.displayName,
      is_primary_key: value.isPrimaryKey,
      is_title: value.isTitle,
      source_column: value.sourceColumn,
    };
  },
};
